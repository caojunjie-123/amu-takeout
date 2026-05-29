package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.Emp;
import com.amu.amutakeout.pojo.QueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpMapper {


    List<Emp> pageinfo(QueryParam queryParam);

    void insertEmp(Emp emp);

    void updateById(Emp emp);


    void changeStatus(Long id, Object status);

    Emp getByUsername(String username);
}
