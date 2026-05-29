package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Service.OrderService;
import com.amu.amutakeout.pojo.Order;
import com.amu.amutakeout.pojo.OrderPageQuery;
import com.amu.amutakeout.pojo.PageResult;
import com.amu.amutakeout.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("admin/orders")
public class AdminOrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    public Result Page(OrderPageQuery  query){
        PageResult pageresult =orderService.pageQuery(query);
        return Result.success(pageresult);
    }
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id){
        Order order =orderService.getById(id);
        return Result.success(order);
    }
    @PatchMapping("/{id}/{status}")
    public Result updateStatus(@PathVariable Long id, @RequestBody Map<String,Object> requestBody){

        orderService.updateById(id,requestBody.get("status"));
        return Result.success();
    }
    @GetMapping("/statistics")
    public Result statistics() {
        Map<String, Long> map = orderService.statistics();
        return Result.success(map);
    }
}
