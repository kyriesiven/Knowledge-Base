package com.siven.wiki.controller;


import com.siven.wiki.req.EbookReq;
import com.siven.wiki.resp.CommonResp;
import com.siven.wiki.resp.EbookResp;
import com.siven.wiki.resp.PageResp;
import com.siven.wiki.service.EbookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController // RestController返回字符串    Controller返回页面
@RequestMapping("/ebook")
public class EbookController {

    @Resource
    private EbookService ebookService;

    @GetMapping("/list")
    public CommonResp EbookList(EbookReq req) {

        CommonResp<PageResp<EbookResp>> resp = new CommonResp<>();
        PageResp<EbookResp> list = ebookService.list(req);
        resp.setContent(list);
        return resp;
    }
}
