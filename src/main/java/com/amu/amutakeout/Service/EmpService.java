package com.amu.amutakeout.Service;

import com.amu.amutakeout.pojo.Emp;
import com.amu.amutakeout.pojo.PageResult;
import com.amu.amutakeout.pojo.QueryParam;

import java.util.Map;

public interface EmpService {
    PageResult page(QueryParam queryParam);

    void insertEmp(Emp emp);


    void updateById(Emp  emp);


    void changeStatus(Long id, Map<String, Object> requestBody);

    Emp getByUsername(String username);
}
