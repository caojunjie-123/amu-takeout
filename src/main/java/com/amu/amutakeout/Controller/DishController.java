package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Service.DishService;
import com.amu.amutakeout.pojo.Dish;
import com.amu.amutakeout.pojo.DishPageQuery;
import com.amu.amutakeout.pojo.PageResult;
import com.amu.amutakeout.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/dishes")
public class DishController {
    @Autowired
    private DishService dishService;

    @GetMapping
    public Result Page(DishPageQuery  query){
        PageResult<Dish> pageResult =dishService.pageQuery(query);
        return Result.success(pageResult);
    }
    @PostMapping
    public Result add(@RequestBody Dish dish){
        dishService.insert(dish);
        return Result.success();
    }
    @PutMapping("/{id}")
    public Result update(@PathVariable Long id, @RequestBody Dish dish){
        dish.setId(id);
        dishService.update(dish);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result get(@PathVariable Long id){
        Dish dish = dishService.getById(id);
        if (dish == null){
            return Result.error("菜品不存在");
        };
        return Result.success(dish);
    }
    @DeleteMapping
    public Result delete(@RequestParam List<Long> ids){
        if (ids == null || ids.size() == 0)
        {
            return Result.error("请选择要删除的菜品");
        }
        dishService.deleteById(ids);
        return Result.success();
    }

    @PatchMapping("/{id}/status")
    public Result updateStatus(@PathVariable Long id,@RequestBody Map<String,Object> requestBody){
        dishService.updateById(id,requestBody.get("status"));
        return Result.success();
    }
    @GetMapping("/list")
    public Result list(DishPageQuery  query){
        List<Dish> list = dishService.list(query);
        return Result.success(list);
    }
}
