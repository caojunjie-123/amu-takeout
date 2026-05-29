package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.SetMealDish;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SetMealDishMapper {
    void insert(List<SetMealDish> setmealDishes);


    List<SetMealDish> getBySetMealId(Long setMealId);

    void deleteBySetMealId(Long setMealId);
}
