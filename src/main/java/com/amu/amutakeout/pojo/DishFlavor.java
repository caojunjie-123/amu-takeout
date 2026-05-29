package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DishFlavor {
    private Long id;
    private String name;
    private Long dishId;
    private String value;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
