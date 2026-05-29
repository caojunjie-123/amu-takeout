package com.amu.amutakeout.pojo;

import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SetMealDish {
    private Long id;
    private Long setMealId;
    private Long dishId;
    private String name;
    private  Double price;
    private Integer  copies;
}
