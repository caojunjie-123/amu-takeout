package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.DishFlavor;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DishFlavorMapper {
    void deleteByDishId(Long id);

    void insert(List<DishFlavor> dishFlavors);

    List<DishFlavor> getByDishId(Long id);
}
