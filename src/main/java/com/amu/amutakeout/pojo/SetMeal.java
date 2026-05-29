package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SetMeal {
    private Long id;
    private Long categoryId;
    private String name;
    private Double price;
    private String image;
    private String description;
    private List<SetMealDish> setmealDishes;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
