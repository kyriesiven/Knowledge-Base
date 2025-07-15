package com.siven.wiki.service;


import com.siven.wiki.domain.Ebook;
import com.siven.wiki.domain.EbookExample;
import com.siven.wiki.mapper.EbookMapper;
import com.siven.wiki.req.EbookReq;
import com.siven.wiki.resp.EbookResp;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class EbookService{

    @Resource
    private EbookMapper ebookMapper;

    public List<EbookResp> list(EbookReq req){

        EbookExample ebookExample = new EbookExample();
        EbookExample.Criteria criteria = ebookExample.createCriteria();   // Criteria 对象，供后续链式调用
        criteria.andNameLike("%" + req.getName() + "%");   // 模糊查询

        List<Ebook> ebookList = ebookMapper.selectByExample(ebookExample);  // 查询

        List<EbookResp> respList = new ArrayList<>();
        for (Ebook ebook : ebookList){
            EbookResp ebookResp = new EbookResp();
            BeanUtils.copyProperties(ebook,ebookResp);  // 拷贝属性：ebook -> ebookResp
            respList.add(ebookResp);
        }

        return respList;
    }

}
