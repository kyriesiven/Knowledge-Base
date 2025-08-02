package com.siven.wiki.service;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.siven.wiki.domain.Category;
import com.siven.wiki.domain.CategoryExample;
import com.siven.wiki.mapper.CategoryMapper;
import com.siven.wiki.req.CategoryQueryReq;
import com.siven.wiki.req.CategorySaveReq;
import com.siven.wiki.resp.CategoryQueryResp;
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
public class CategoryService {

    private static final Logger LOG = LoggerFactory.getLogger(CategoryService.class);

    @Resource
    private CategoryMapper categoryMapper;

    @Resource
    private SnowFlake snowFlake;


    public List<CategoryQueryResp> all(){

        CategoryExample categoryExample = new CategoryExample();
        categoryExample.setOrderByClause("sort asc");  // 按顺序
        List<Category> categoryList = categoryMapper.selectByExample(categoryExample);  // 查询

        // 列表复制                                categoryList拷贝至目标类型CategoryResp
        List<CategoryQueryResp> list = CopyUtil.copyList(categoryList, CategoryQueryResp.class);



        return list;
    }

    public PageResp<CategoryQueryResp> list(CategoryQueryReq req){

        CategoryExample categoryExample = new CategoryExample();
        categoryExample.setOrderByClause("sort asc");  // 按顺序
        CategoryExample.Criteria criteria = categoryExample.createCriteria();   // Criteria 对象，供后续链式调用


        /**
         * 实现了分页查询电子书列表的功能。
         * 通过PageHelper插件对查询结果进行分页处理，获取当前页数据，
         * 并使用PageInfo封装分页信息（如总行数、总页数），最后记录日志输出分页详情。
         */
        PageHelper.startPage(req.getPage(), req.getSize());  // 开启分页插件，设置当前页码和每页显示条数
        List<Category> categoryList = categoryMapper.selectByExample(categoryExample);  // 查询
        PageInfo<Category> pageInfo = new PageInfo<>(categoryList);
        LOG.info("总行数：{}", pageInfo.getTotal());
        LOG.info("总页数：{}", pageInfo.getPages());

//        List<CategoryResp> respList = new ArrayList<>();
//        for (Category category : categoryList){
//              //CategoryResp categoryResp = new CategoryResp();
//              //BeanUtils.copyProperties(category,categoryResp);  // 拷贝属性：category -> categoryResp

//              // 对象复制
//              CategoryResp categoryResp = CopyUtil.copy(category, CategoryResp.class);

//            respList.add(categoryResp);
//        }


        // 列表复制                                categoryList拷贝至目标类型CategoryResp
        List<CategoryQueryResp> List = CopyUtil.copyList(categoryList, CategoryQueryResp.class);

        PageResp<CategoryQueryResp> pageResp = new PageResp();
        pageResp.setTotal(pageInfo.getTotal());
        pageResp.setList(List);

        return pageResp;
    }

    /**
     * 保存前端编辑
     */
    public void save(CategorySaveReq req){

        // 将请求参数变为实体
        Category category = CopyUtil.copy(req, Category.class);

        if (ObjectUtils.isEmpty(req.getId())){
            // 新增
            category.setId(snowFlake.nextId());
            categoryMapper.insert(category);
        }else {
            // 更新
                                    // 传入实体category
            categoryMapper.updateByPrimaryKey(category);
        }

    }

    /**
     * 删除
     */
    public void delete(Long id){
        categoryMapper.deleteByPrimaryKey(id);
    }

}
