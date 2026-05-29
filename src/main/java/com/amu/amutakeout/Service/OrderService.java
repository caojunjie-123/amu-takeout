package com.amu.amutakeout.Service;

import com.amu.amutakeout.pojo.*;

import java.util.List;
import java.util.Map;

public interface OrderService {
    PageResult pageQuery(OrderPageQuery query);

    Order getById(Long id);

    Order getUserOrderById(Long id);

    void updateById(Long id, Object status);

    Map<String, Long> statistics();

    Order submitorder(UserOrder userorder);

    void pay(Long id);

    PageResult<Order> UserPageQuery(UserOrderPageQuery query);

    void cancelUserOrder(Long id);

    void repeatOrder(Long sourceOrderId);

    void remindOrder(Long id);
}
