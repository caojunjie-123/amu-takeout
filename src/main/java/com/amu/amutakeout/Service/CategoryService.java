package com.amu.amutakeout.Service;

import com.amu.amutakeout.pojo.Category;
import com.amu.amutakeout.pojo.CategoryPageQuery;
import com.amu.amutakeout.pojo.PageResult;

import java.util.List;
import java.util.Map;

public interface CategoryService {
    PageResult pageQuery(CategoryPageQuery query);

    void insert(Category category);

    void update(Category category);

    void deleteById(Long id);


    void updateStatus(Long id, Object status);

    List<Category> queryType(Integer type);
}
