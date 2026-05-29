package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.Category;
import com.amu.amutakeout.pojo.CategoryPageQuery;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface CategoryMapper {
    List<Category> pageQuery(CategoryPageQuery query);

    void insert(Category category);


    void update(Category category);

    void deleteById(Long id);

    void updateStatus(Long id, Object status);

    List<Category> queryType(Integer type);
}
