package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.Dish;
import com.amu.amutakeout.pojo.DishPageQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DishMapper {
    List<Dish> pageQuery(DishPageQuery query);

    void insert(Dish dish);

    void update(Dish dish);

    Dish getById(Long id);

    void deleteById(@Param("ids") List<Long> ids);

    void updateStatus(@Param("id") Long id, @Param("status") Object status);

    List<Dish> queryDishes(Integer categoryId);

    List<Dish> list(DishPageQuery query);
}
