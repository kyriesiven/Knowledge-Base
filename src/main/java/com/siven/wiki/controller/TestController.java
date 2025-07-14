package com.siven.wiki.controller;

import com.siven.wiki.domain.Test;
import com.siven.wiki.service.TestService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController // RestController返回字符串    Controller返回页面
public class TestController {

    @Value("${text.hello:TEST}") // 获取配置文件的text.hello值,默认值为：TEST
    private String testHello;

    @RequestMapping("/hello")
    public String hello() {
        return testHello;
    }

    @Resource
    private TestService testService;

    @GetMapping("/test/list")
    public List<Test> list() {
        return testService.list();
    }
}
