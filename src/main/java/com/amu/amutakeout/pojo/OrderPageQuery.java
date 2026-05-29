package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderPageQuery {
    private Integer page=1;
    private Integer pageSize=10;
    private String number;
    private String phone;
    private Integer status;
}
