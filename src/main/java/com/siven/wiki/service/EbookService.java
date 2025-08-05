package com.siven.wiki.service;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.siven.wiki.domain.Ebook;
import com.siven.wiki.domain.EbookExample;
import com.siven.wiki.mapper.EbookMapper;
import com.siven.wiki.req.EbookQueryReq;
import com.siven.wiki.req.EbookSaveReq;
import com.siven.wiki.resp.EbookQueryResp;
import com.siven.wiki.resp.PageResp;
import com.siven.wiki.util.CopyUtil;
import com.siven.wiki.util.SnowFlake;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.List;

@Service
public class EbookService{

    private static final Logger LOG = LoggerFactory.getLogger(EbookService.class);

    @Resource
    private EbookMapper ebookMapper;

    @Resource
    private SnowFlake snowFlake;

    public PageResp<EbookQueryResp> list(EbookQueryReq req){

        EbookExample ebookExample = new EbookExample();
        EbookExample.Criteria criteria = ebookExample.createCriteria();   // Criteria 对象，供后续链式调用
        if(!ObjectUtils.isEmpty(req.getName())) {
            criteria.andNameLike("%" + req.getName() + "%");   // 模糊查询
        }
        if (!ObjectUtils.isEmpty(req.getCategoryId2())) {
            criteria.andCategory2IdEqualTo(req.getCategoryId2());
        }


        /**
         * 实现了分页查询电子书列表的功能。
         * 通过PageHelper插件对查询结果进行分页处理，获取当前页数据，
         * 并使用PageInfo封装分页信息（如总行数、总页数），最后记录日志输出分页详情。
         */
        PageHelper.startPage(req.getPage(), req.getSize());  // 开启分页插件，设置当前页码和每页显示条数
        List<Ebook> ebookList = ebookMapper.selectByExample(ebookExample);  // 查询
        PageInfo<Ebook> pageInfo = new PageInfo<>(ebookList);
        LOG.info("总行数：{}", pageInfo.getTotal());
        LOG.info("总页数：{}", pageInfo.getPages());

//        List<EbookResp> respList = new ArrayList<>();
//        for (Ebook ebook : ebookList){
//              //EbookResp ebookResp = new EbookResp();
//              //BeanUtils.copyProperties(ebook,ebookResp);  // 拷贝属性：ebook -> ebookResp

//              // 对象复制
//              EbookResp ebookResp = CopyUtil.copy(ebook, EbookResp.class);

//            respList.add(ebookResp);
//        }


        // 列表复制                                ebookList拷贝至目标类型EbookResp
        List<EbookQueryResp> List = CopyUtil.copyList(ebookList, EbookQueryResp.class);

        PageResp<EbookQueryResp> pageResp = new PageResp();
        pageResp.setTotal(pageInfo.getTotal());
        pageResp.setList(List);

        return pageResp;
    }

    /**
     * 保存前端编辑
     */
    public void save(EbookSaveReq req){

        // 将请求参数变为实体
        Ebook ebook = CopyUtil.copy(req, Ebook.class);

        if (ObjectUtils.isEmpty(req.getId())){
            // 新增
            ebook.setId(snowFlake.nextId());
            ebook.setDocCount(0);
            ebook.setViewCount(0);
            ebook.setVoteCount(0);
            ebookMapper.insert(ebook);
        }else {
            // 更新
                                    // 传入实体ebook
            ebookMapper.updateByPrimaryKey(ebook);
        }

    }

    /**
     * 删除
     */
    public void delete(Long id){
        ebookMapper.deleteByPrimaryKey(id);
    }

}
