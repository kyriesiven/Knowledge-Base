package com.siven.wiki.service;

import com.siven.wiki.domain.Test;
import com.siven.wiki.mapper.TestMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class TestService {

    @Resource
    private TestMapper testMapper;

    public List<Test> list(){
        return testMapper.testList();
    }

}
