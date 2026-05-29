package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Service.SetMealService;
import com.amu.amutakeout.pojo.PageResult;
import com.amu.amutakeout.pojo.Result;
import com.amu.amutakeout.pojo.SetMeal;
import com.amu.amutakeout.pojo.SetMealPageQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/setmeals")
public class AdminSetMealController {
    @Autowired
    private SetMealService setMealService;
    @GetMapping
    public Result Page(SetMealPageQuery  query){
        PageResult pageResult =setMealService.pageQuery(query);
        return Result.success(pageResult);
    }
    @PostMapping
    public Result add(@RequestBody SetMeal setMeal){
        setMealService.insert(setMeal);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result query(@PathVariable Long id){
        SetMeal setMeal = setMealService.query(id);
        return Result.success(setMeal);
    }
    @PutMapping("/{id}")
    public Result update(@PathVariable Long id, @RequestBody SetMeal setMeal){
        setMeal.setId(id);
        setMealService.update(setMeal);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam List<Long> ids){
        if (ids == null || ids.size() == 0){
            return Result.error("请选择要删除的套餐");
        }
        setMealService.deleteById(ids);
        return Result.success();
    }
    @PatchMapping("/{id}/status")
    public Result updateStatus(@PathVariable Long id,@RequestBody Map<String,Object> requestBody){
        setMealService.updateStatusById(id,requestBody.get("status"));
        return Result.success();
    }
}
