package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Service.DishService;
import com.amu.amutakeout.pojo.Dish;
import com.amu.amutakeout.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/dishes")
public class UserDishController {
    @Autowired
    private DishService dishService;

    @GetMapping
    public Result queryDish(Integer categoryId){
        List<Dish> dishList = dishService.queryDishesById(categoryId);
        return Result.success(dishList);
    }

}
