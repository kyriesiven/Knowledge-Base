package com.siven.wiki.controller;


import com.siven.wiki.req.EbookQueryReq;
import com.siven.wiki.req.EbookSaveReq;
import com.siven.wiki.resp.CommonResp;
import com.siven.wiki.resp.EbookQueryResp;
import com.siven.wiki.resp.PageResp;
import com.siven.wiki.service.EbookService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

@RestController // RestController返回字符串    Controller返回页面
@RequestMapping("/ebook")
public class EbookController {

    @Resource
    private EbookService ebookService;

    @GetMapping("/list")
    public CommonResp EbookList(@Valid EbookQueryReq req) {

        CommonResp<PageResp<EbookQueryResp>> resp = new CommonResp<>();
        PageResp<EbookQueryResp> list = ebookService.list(req);
        resp.setContent(list);
        return resp;
    }

    @PostMapping("/save")
    public CommonResp save(@Valid @RequestBody EbookSaveReq req) {

        CommonResp resp = new CommonResp<>();
        ebookService.save(req);
        return resp;
    }

    @DeleteMapping("/delete{id}")
    public CommonResp delete(@PathVariable Long id) {

        CommonResp resp = new CommonResp<>();
        ebookService.delete(id);
        return resp;
    }
}
