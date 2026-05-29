package com.amu.amutakeout.Service.EmpServiceImpl;

import com.amu.amutakeout.Context.BaseContext;
import com.amu.amutakeout.Mapper.OrderDetailMapper;
import com.amu.amutakeout.Mapper.OrderMapper;
import com.amu.amutakeout.Mapper.ShoppingCartMapper;
import com.amu.amutakeout.Service.OrderService;
import com.amu.amutakeout.pojo.*;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private OrderDetailMapper orderDetailMapper;
    @Autowired
    private ShoppingCartMapper shoppingCartMapper;

    @Override
    public PageResult pageQuery(OrderPageQuery query) {
        PageHelper.startPage(query.getPage(), query.getPageSize());
        List<Order> records = orderMapper.pageQuery(query);
        Page<Order> p = (Page<Order>)records;
        return new PageResult<>(p.getTotal(), records);
    }

    @Override
    public Order getById(Long id) {
        Order order =orderMapper.getById(id);
        if (order != null){
        List<OrderDetail> orderDtails =orderDetailMapper.getByOrderId(id);
        order.setOrderDetails(orderDtails);
        }
        return order;
    }

    @Override
    public Order getUserOrderById(Long id) {
        Long userId = currentUserId();
        Order order = orderMapper.getByIdAndUserId(id, userId);
        if (order != null) {
            order.setOrderDetails(orderDetailMapper.getByOrderId(id));
        }
        return order;
    }

    @Override
    public void updateById(Long id, Object status) {
        orderMapper.updateStatus(id,status);
    }

    @Override

    public Map<String, Long> statistics() {
        Map<String, Long> map = new HashMap<>();

        map.put("toBeConfirmed", orderMapper.countByStatus(2));
        map.put("confirmed", orderMapper.countByStatus(3));
        map.put("deliveryInProgress", orderMapper.countByStatus(4));
        map.put("completed", orderMapper.countByStatus(5));

        return map;
    }

    @Override
    public Order submitorder(UserOrder userorder) {
        Long userId = currentUserId();
        Long addressBookId = userorder.getAddressBookId() == null ? userorder.getAddressId() : userorder.getAddressBookId();
        List<ShoppingCart> cartItems = shoppingCartMapper.listByUserId(userId);

        Order order = new Order();

        order.setAddressBookId(addressBookId);
        order.setPayMethod(userorder.getPayMethod());
        order.setRemark(userorder.getRemark());
        order.setTablewareNumber(userorder.getTablewareNumber());
        order.setAmount(userorder.getAmount());
        order.setNumber(String.valueOf(System.currentTimeMillis()));
        order.setStatus(2);
        order.setPayStatus(0);
        order.setOrderTime(LocalDateTime.now());
        order.setUserId(userId);

        orderMapper.insert(order);

        if (!cartItems.isEmpty()) {
            List<OrderDetail> details = cartItems.stream().map(item -> {
                OrderDetail detail = new OrderDetail();
                detail.setOrderId(order.getId());
                detail.setDishId(item.getDishId());
                detail.setSetmealId(item.getSetmealId());
                detail.setName(item.getName());
                detail.setNumber(item.getNumber());
                detail.setAmount(item.getAmount());
                return detail;
            }).toList();
            orderDetailMapper.insertBatch(details);
        }
        return order;
    }

    @Override
    public void pay(Long id) {
        Long userId = currentUserId();
        orderMapper.pay(id, userId);
    }

    @Override
    public PageResult<Order> UserPageQuery(UserOrderPageQuery query) {
        Long userId = currentUserId();
        query.setUserId(userId);

        PageHelper.startPage(query.getPage(), query.getPageSize());
        List<Order> records = orderMapper.UserPageQuery(query);
        Page<Order> p = (Page<Order>)records;
        return new PageResult<>(p.getTotal(), records);
    }

    @Override
    public void cancelUserOrder(Long id) {
        orderMapper.updateUserOrderStatus(id, currentUserId(), 6);
    }

    @Override
    public void repeatOrder(Long sourceOrderId) {
        Long userId = currentUserId();
        Order order = orderMapper.getByIdAndUserId(sourceOrderId, userId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        List<OrderDetail> details = orderDetailMapper.getByOrderId(sourceOrderId);
        for (OrderDetail detail : details) {
            ShoppingCart cart = new ShoppingCart();
            cart.setUserId(userId);
            cart.setDishId(detail.getDishId());
            cart.setSetmealId(detail.getSetmealId());
            cart.setDishFlavor("");
            cart.setNumber(detail.getNumber());
            cart.setAmount(detail.getAmount());
            shoppingCartMapper.insert(cart);
        }
    }

    @Override
    public void remindOrder(Long id) {
        Order order = orderMapper.getByIdAndUserId(id, currentUserId());
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
    }

    private Long currentUserId() {
        Long userId = BaseContext.getCurrentId();
        if (userId == null) {
            throw new RuntimeException("用户未登录");
        }
        return userId;
    }
}
