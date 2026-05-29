package com.amu.amutakeout.Service.EmpServiceImpl;

import com.amu.amutakeout.Mapper.EmpMapper;
import com.amu.amutakeout.Service.EmpService;
import com.amu.amutakeout.pojo.Emp;
import com.amu.amutakeout.pojo.PageResult;
import com.amu.amutakeout.pojo.QueryParam;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    @Override
    public PageResult page(QueryParam queryParam) {
        PageHelper.startPage(queryParam.getPage(), queryParam.getPageSize());
        List<Emp> records = empMapper.pageinfo(queryParam);
        Page<Emp> p = (Page<Emp>) records;
        return new PageResult<>(p.getTotal(), records);

    }

    @Override
    public void insertEmp(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insertEmp(emp);
    }

    @Override
    public void updateById(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
    }

    @Override
    public void changeStatus(Long id, Map<String, Object> requestBody) {
        empMapper.changeStatus(id,requestBody.get("status"));
    }

    @Override
    public Emp getByUsername(String username) {
        Emp emp = empMapper.getByUsername(username);
        return emp;
    }


}



