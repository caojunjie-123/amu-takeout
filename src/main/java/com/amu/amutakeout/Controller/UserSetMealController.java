package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Service.SetMealService;
import com.amu.amutakeout.pojo.Result;
import com.amu.amutakeout.pojo.SetMeal;
import com.amu.amutakeout.pojo.SetMealDish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/setmeals")
public class UserSetMealController {
    @Autowired
    private SetMealService setMealService;
    @GetMapping
    public Result list(Long categoryId){
        List<SetMeal> list = setMealService.querySetMealById(categoryId);
        return Result.success(list);
    }

    @GetMapping("/{id}/dishes")
    public Result query(@PathVariable Long id){
        List<SetMealDish> list =setMealService.queryDishesById(id);
        return Result.success(list);
    }
}
