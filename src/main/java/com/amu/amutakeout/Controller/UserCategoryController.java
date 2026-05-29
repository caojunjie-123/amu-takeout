package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Service.CategoryService;
import com.amu.amutakeout.Service.DishService;
import com.amu.amutakeout.pojo.Category;
import com.amu.amutakeout.pojo.Dish;
import com.amu.amutakeout.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserCategoryController {
    @Autowired
    private CategoryService categoryService;
    @GetMapping("/categories")
    public Result queryType(Integer  type){
        List<Category> categoryList =  categoryService.queryType(type);
        return Result.success(categoryList);
    }

}
