package com.amu.amutakeout.Service;

import com.amu.amutakeout.pojo.PageResult;
import com.amu.amutakeout.pojo.SetMeal;
import com.amu.amutakeout.pojo.SetMealDish;
import com.amu.amutakeout.pojo.SetMealPageQuery;

import java.util.List;

public interface SetMealService {
    PageResult pageQuery(SetMealPageQuery query);

    void insert(SetMeal setMeal);

    SetMeal query(Long id);

    void update( SetMeal setMeal);

    void deleteById(List<Long> ids);

    void updateStatusById(Long id, Object status);

    List<SetMeal> querySetMealById(Long categoryId);

    List<SetMealDish> queryDishesById(Long id);
}
