package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.SetMeal;
import com.amu.amutakeout.pojo.SetMealPageQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
@Mapper
public interface SetMealMapper {
    List<SetMeal> pageQuery(SetMealPageQuery query);

    void insert(SetMeal setMeal);

    SetMeal query(Long id);

    void update(SetMeal setMeal);

    void deleteById(List<Long> ids);

    void updateStatus(@Param("id") Long id, @Param("status") Object status);

    List<SetMeal> getByCategoryId(Long categoryId);
}
