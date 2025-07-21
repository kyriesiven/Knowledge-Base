package com.siven.wiki.service;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.siven.wiki.domain.Ebook;
import com.siven.wiki.domain.EbookExample;
import com.siven.wiki.mapper.EbookMapper;
import com.siven.wiki.req.EbookReq;
import com.siven.wiki.resp.EbookResp;
import com.siven.wiki.util.CopyUtil;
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

    public List<EbookResp> list(EbookReq req){

        EbookExample ebookExample = new EbookExample();
        EbookExample.Criteria criteria = ebookExample.createCriteria();   // Criteria 对象，供后续链式调用
        if(!ObjectUtils.isEmpty(req.getName())) {
            criteria.andNameLike("%" + req.getName() + "%");   // 模糊查询
        }


        PageHelper.startPage(1, 3);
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

        // 列表复制
        List<EbookResp> List = CopyUtil.copyList(ebookList, EbookResp.class);


        return List;
    }

}
