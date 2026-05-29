package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Service.CategoryService;
import com.amu.amutakeout.pojo.Category;
import com.amu.amutakeout.pojo.CategoryPageQuery;
import com.amu.amutakeout.pojo.PageResult;
import com.amu.amutakeout.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/categories")
public class AdminCategoryController {
    @Autowired
    private CategoryService categoryService;


    @GetMapping
    public Result Page(CategoryPageQuery  query){
        PageResult pageResult =categoryService.pageQuery(query);
        return Result.success(pageResult);

    }

    @GetMapping("/list")
    public Result list(Integer type){
        List<Category> categoryList = categoryService.queryType(type);
        return Result.success(categoryList);
    }

    @PostMapping
    public Result add(@RequestBody Category category){
        categoryService.insert(category);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result update(@RequestBody Category category){
        categoryService.update(category);
        return Result.success();
    }
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id){
        categoryService.deleteById(id);
        return Result.success();
    }

    @PatchMapping("/{id}/status")
    public Result updateStatus(@PathVariable Long id,@RequestBody Map<String,Object> requestBody){
        categoryService.updateStatus(id,requestBody.get("status"));

        return Result.success();
    }
}
