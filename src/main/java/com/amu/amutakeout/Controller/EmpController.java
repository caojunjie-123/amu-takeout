package com.amu.amutakeout.Controller;

import com.amu.amutakeout.JWTutils.JwtUtil;
import com.amu.amutakeout.Service.EmpService;
import com.amu.amutakeout.pojo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class EmpController {
    @Value("${sky.jwt.admin-secret-key}")
    private String adminSecretKey;

    @Value("${sky.jwt.admin-ttl}")
    private Long adminTtl;
    @Autowired
    private EmpService empService;
    @GetMapping("/employees")
    public Result Page(QueryParam queryParam){
        PageResult pageResult = empService.page(queryParam);
        return Result.success(pageResult);
    }
    @PostMapping("/employees")
    public Result add(@RequestBody Emp emp){
        empService.insertEmp(emp);
        return Result.success();
    }

    @PutMapping("/employees/{id}")
    public Result update(@RequestBody Emp emp){
        empService.updateById(emp);
        return Result.success();
    }
    @PatchMapping("/employees/{id}/status")
    public Result patch(@PathVariable Long id, @RequestBody Map<String,Object> requestBody){
        empService.changeStatus(id,requestBody);
        return Result.success();
    }
    @PostMapping("/tokens")
    public Result login(@RequestBody EmpLoginDTO  empdto){
        Emp emp = empService.getByUsername(empdto.getUsername());
        if(emp == null){
            return Result.error("用户不存在");
        }
        if(!emp.getPassword().equals(empdto.getPassword())){
            return Result.error("密码错误");
        }
        if (emp.getStatus() != 1) {
            return Result.error("账号已禁用");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("empId", emp.getId());


        String token = JwtUtil.createJWT(adminSecretKey, adminTtl, claims);

        return Result.success(new LoginVO(emp.getId(), emp.getName(), token));
    }


    }

