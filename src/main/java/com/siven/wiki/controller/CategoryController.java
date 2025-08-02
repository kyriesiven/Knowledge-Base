package com.siven.wiki.controller;


import com.siven.wiki.req.CategoryQueryReq;
import com.siven.wiki.req.CategorySaveReq;
import com.siven.wiki.resp.CategoryQueryResp;
import com.siven.wiki.resp.CommonResp;
import com.siven.wiki.resp.PageResp;
import com.siven.wiki.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

@RestController // RestController返回字符串    Controller返回页面
@RequestMapping("/category")
public class CategoryController {

    @Resource
    private CategoryService categoryService;

    @GetMapping("/all")
    public CommonResp all() {

        CommonResp<List<CategoryQueryResp>> resp = new CommonResp<>();
        List<CategoryQueryResp> list = categoryService.all();
        resp.setContent(list);
        return resp;
    }

    @GetMapping("/list")
    public CommonResp CategoryList(@Valid CategoryQueryReq req) {

        CommonResp<PageResp<CategoryQueryResp>> resp = new CommonResp<>();
        PageResp<CategoryQueryResp> list = categoryService.list(req);
        resp.setContent(list);
        return resp;
    }

    @PostMapping("/save")
    public CommonResp save(@Valid @RequestBody CategorySaveReq req) {

        CommonResp resp = new CommonResp<>();
        categoryService.save(req);
        return resp;
    }

    @DeleteMapping("/delete{id}")
    public CommonResp delete(@PathVariable Long id) {

        CommonResp resp = new CommonResp<>();
        categoryService.delete(id);
        return resp;
    }
}
