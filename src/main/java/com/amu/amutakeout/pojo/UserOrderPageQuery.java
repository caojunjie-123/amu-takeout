package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOrderPageQuery {
    private Integer page=1;
    private Integer pageSize=10;
    private Integer status;
    private Long userId;
}
