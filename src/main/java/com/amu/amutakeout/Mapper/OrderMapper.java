package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.Order;
import com.amu.amutakeout.pojo.OrderPageQuery;
import com.amu.amutakeout.pojo.UserOrderPageQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderMapper {
    List<Order> pageQuery(OrderPageQuery query);

    Order getById(Long id);

    Order getByIdAndUserId(@Param("id") Long id, @Param("userId") Long userId);

    void updateStatus(@Param("id") Long id, @Param("status") Object status);

    Long countByStatus(int i);

    void insert(Order order);

    void pay(@Param("id") Long id, @Param("userId") Long userId);

    List<Order> UserPageQuery(UserOrderPageQuery query);

    void updateUserOrderStatus(@Param("id") Long id, @Param("userId") Long userId, @Param("status") Integer status);
}
