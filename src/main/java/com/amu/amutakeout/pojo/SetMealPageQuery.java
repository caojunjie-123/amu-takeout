package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SetMealPageQuery {
    private Integer page=1;
    private Integer pageSize=10;
    private String name;
    private Long categoryId;
    private Integer status;
}
