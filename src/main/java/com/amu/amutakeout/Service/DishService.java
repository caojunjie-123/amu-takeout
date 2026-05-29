package com.amu.amutakeout.Service;

import com.amu.amutakeout.pojo.Dish;
import com.amu.amutakeout.pojo.DishPageQuery;
import com.amu.amutakeout.pojo.PageResult;

import java.util.List;

public interface DishService {
    PageResult<Dish> pageQuery(DishPageQuery query);

    void insert(Dish dish);

    void update(Dish dish);

    Dish getById(Long id);

    void deleteById(List<Long> ids);

    void updateById(Long id, Object status);

    List<Dish> queryDishesById(Integer categoryId);

    List<Dish> list(DishPageQuery query);
}
