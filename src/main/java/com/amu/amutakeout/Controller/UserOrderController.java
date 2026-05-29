package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Service.OrderService;
import com.amu.amutakeout.pojo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user/orders")
public class UserOrderController {
    @Autowired
    private OrderService orderService;
    @PostMapping
    public Result submit(@RequestBody UserOrder userorder){
        return Result.success(orderService.submitorder(userorder));
    }
    @PostMapping("/{id}/payments")
    public Result pay(@PathVariable Long id){
        orderService.pay(id);
        return Result.success();
    }
    @GetMapping
    public Result pageQuery(UserOrderPageQuery query){
        PageResult<Order> pageResult = orderService.UserPageQuery(query);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result detail(@PathVariable Long id) {
        return Result.success(orderService.getUserOrderById(id));
    }

    @PatchMapping("/{id}/status")
    public Result cancel(@PathVariable Long id) {
        orderService.cancelUserOrder(id);
        return Result.success();
    }

    @PostMapping("/{id}/reminders")
    public Result remind(@PathVariable Long id) {
        orderService.remindOrder(id);
        return Result.success();
    }
}
