package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DishPageQuery {
    private Integer page=1;
    private Integer pageSize=10;
    private String name;
    private Integer status;
    private Long categoryId;
}
