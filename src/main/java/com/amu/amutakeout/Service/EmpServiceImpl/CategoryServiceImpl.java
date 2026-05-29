package com.amu.amutakeout.Service.EmpServiceImpl;

import com.amu.amutakeout.Mapper.CategoryMapper;
import com.amu.amutakeout.Service.CategoryService;
import com.amu.amutakeout.pojo.Category;
import com.amu.amutakeout.pojo.CategoryPageQuery;
import com.amu.amutakeout.pojo.PageResult;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public PageResult pageQuery(CategoryPageQuery query) {
        PageHelper.startPage(query.getPage(), query.getPageSize());
        List<Category> records = categoryMapper.pageQuery(query);
        Page<Category> p = (Page<Category>) records;
        return new PageResult<>(p.getTotal(), records);
    }

    @Override
    public void insert(Category category) {
        category.setCreateTime(LocalDateTime.now());
        category.setUpdateTime(LocalDateTime.now());
        category.setStatus(1);
        categoryMapper.insert(category);
    }

    @Override
    public void update(Category category) {
        category.setUpdateTime(LocalDateTime.now());
        categoryMapper.update(category);
    }

    @Override
    public void deleteById(Long id) {
        categoryMapper.deleteById(id);
    }



    @Override
    public void updateStatus(Long id, Object status) {
        categoryMapper.updateStatus(id,status);
    }

    @Override
    public List<Category> queryType(Integer type) {
        List<Category> categoryList =categoryMapper.queryType(type);
        return categoryList;
    }

}
