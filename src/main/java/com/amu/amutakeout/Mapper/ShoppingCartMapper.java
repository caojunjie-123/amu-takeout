package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.ShoppingCart;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {
    List<ShoppingCart> listByUserId(Long userId);

    ShoppingCart getSameItem(ShoppingCart shoppingCart);

    void insert(ShoppingCart shoppingCart);

    void updateNumber(@Param("id") Long id, @Param("userId") Long userId, @Param("number") Integer number);

    void incrementNumber(@Param("id") Long id, @Param("userId") Long userId);

    void deleteByIdAndUserId(@Param("id") Long id, @Param("userId") Long userId);

    void cleanByUserId(Long userId);
}
