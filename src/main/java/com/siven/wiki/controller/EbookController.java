package com.siven.wiki.controller;


import com.siven.wiki.domain.Ebook;
import com.siven.wiki.resp.CommonResp;
import com.siven.wiki.service.EbookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController // RestController返回字符串    Controller返回页面
@RequestMapping("/ebook")
public class EbookController {

    @Resource
    private EbookService ebookService;

    @GetMapping("/list")
    public CommonResp EbookList() {

        CommonResp<List<Ebook>> resp = new CommonResp<>();
        List<Ebook> list =ebookService.list();
        resp.setContent(list);
        return resp;
    }
}
