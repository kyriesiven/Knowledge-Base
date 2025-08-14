package com.siven.wiki.service;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.siven.wiki.domain.Content;
import com.siven.wiki.domain.Doc;
import com.siven.wiki.domain.DocExample;
import com.siven.wiki.exception.BusinessException;
import com.siven.wiki.exception.BusinessExceptionCode;
import com.siven.wiki.mapper.ContentMapper;
import com.siven.wiki.mapper.DocMapper;
import com.siven.wiki.mapper.DocMapperCust;
import com.siven.wiki.req.DocQueryReq;
import com.siven.wiki.req.DocSaveReq;
import com.siven.wiki.resp.DocQueryResp;
import com.siven.wiki.resp.PageResp;
import com.siven.wiki.util.CopyUtil;
import com.siven.wiki.util.RedisUtil;
import com.siven.wiki.util.RequestContext;
import com.siven.wiki.util.SnowFlake;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.beans.Transient;
import java.util.List;

@Service
public class DocService {

    private static final Logger LOG = LoggerFactory.getLogger(DocService.class);

    @Resource
    private DocMapper docMapper;
    @Resource
    private ContentMapper contentMapper;
    @Resource
    private DocMapperCust docMapperCust;
    @Resource
    public RedisUtil redisUtil;
    @Resource WsService wsService;

    @Resource
    private RocketMQTemplate rocketMQTemplate;

    @Resource
    private SnowFlake snowFlake;


    public List<DocQueryResp> all(Long ebookId){

        DocExample docExample = new DocExample();
        docExample.createCriteria().andEbookIdEqualTo(ebookId);
        docExample.setOrderByClause("sort asc");  // 按顺序
        List<Doc> docList = docMapper.selectByExample(docExample);  // 查询

        // 列表复制                                docList拷贝至目标类型DocResp
        List<DocQueryResp> list = CopyUtil.copyList(docList, DocQueryResp.class);



        return list;
    }

    public PageResp<DocQueryResp> list(DocQueryReq req){

        DocExample docExample = new DocExample();
        docExample.setOrderByClause("sort asc");  // 按顺序
        DocExample.Criteria criteria = docExample.createCriteria();   // Criteria 对象，供后续链式调用


        /**
         * 实现了分页查询电子书列表的功能。
         * 通过PageHelper插件对查询结果进行分页处理，获取当前页数据，
         * 并使用PageInfo封装分页信息（如总行数、总页数），最后记录日志输出分页详情。
         */
        PageHelper.startPage(req.getPage(), req.getSize());  // 开启分页插件，设置当前页码和每页显示条数
        List<Doc> docList = docMapper.selectByExample(docExample);  // 查询
        PageInfo<Doc> pageInfo = new PageInfo<>(docList);
        LOG.info("总行数：{}", pageInfo.getTotal());
        LOG.info("总页数：{}", pageInfo.getPages());

//        List<DocResp> respList = new ArrayList<>();
//        for (Doc doc : docList){
//              //DocResp docResp = new DocResp();
//              //BeanUtils.copyProperties(doc,docResp);  // 拷贝属性：doc -> docResp

//              // 对象复制
//              DocResp docResp = CopyUtil.copy(doc, DocResp.class);

//            respList.add(docResp);
//        }


        // 列表复制                                docList拷贝至目标类型DocResp
        List<DocQueryResp> List = CopyUtil.copyList(docList, DocQueryResp.class);

        PageResp<DocQueryResp> pageResp = new PageResp();
        pageResp.setTotal(pageInfo.getTotal());
        pageResp.setList(List);

        return pageResp;
    }

    /**
     * 保存前端编辑
     */
    @Transient
    public void save(DocSaveReq req){

        // 将请求参数变为实体
        Doc doc = CopyUtil.copy(req, Doc.class);
        Content content = CopyUtil.copy(req, Content.class);

        if (ObjectUtils.isEmpty(req.getId())){
            // 新增
            doc.setId(snowFlake.nextId());
            doc.setViewCount(0);
            doc.setVoteCount(0);
            docMapper.insert(doc);

            // 新增
            content.setId(doc.getId());
            contentMapper.insert(content);
        }else {
            // 更新
                                    // 传入实体doc
            docMapper.updateByPrimaryKey(doc);

            int count = contentMapper.updateByPrimaryKeyWithBLOBs(content);
            if (count == 0){
                // 新增(可能存在文档当没有content内容，所以content表中的id为0)
                contentMapper.insert(content);
            }
        }

    }

    /**
     * 删除
     */
    public void delete(Long id){
        docMapper.deleteByPrimaryKey(id);
    }

    public void delete(List<String> ids){
        DocExample docExample = new DocExample();
        DocExample.Criteria criteria = docExample.createCriteria();
        criteria.andIdIn(ids);
        docMapper.deleteByExample(docExample);
    }

    public String findContent(Long id){
        Content content = contentMapper.selectByPrimaryKey(id);

        // 文档阅读数加1
        docMapperCust.increaseViewCount(id);

        if(ObjectUtils.isEmpty(content)){
            return "";
        }else {
            return content.getContent();
        }
    }


    /**
     * 点赞
     */
    public void vote(Long id) {
//        docMapperCust.increaseVoteCount(id);
        // 远程IP+doc.id作为key，24小时内不能重复
        String ip = RequestContext.getRemoteAddr();
        if (redisUtil.validateRepeat("DOC_VOTE_" + id + "_" + ip, 5 * 24)) {
            docMapperCust.increaseVoteCount(id);
        } else {
            throw new BusinessException(BusinessExceptionCode.VOTE_REPEAT);
        }

        // 推送消息
        Doc docDb = docMapper.selectByPrimaryKey(id);
        String logId = MDC.get("LOG_ID");
        // wsService.sendInfo("【" + docDb.getName() + "】被点赞！", logId);

        // 发送方代码
        rocketMQTemplate.convertAndSend("VOTE_TOPIC", "【" + docDb.getName() + "】被点赞！");
    }


    public void updateEbookInfo(){
        docMapperCust.updateEbookInfo();
    }
}
