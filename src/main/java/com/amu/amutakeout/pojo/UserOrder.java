package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserOrder {
    private Long addressId;
    private Long addressBookId;
    private Integer payMethod;
    private String remark;
    private Integer tablewareNumber;
    private BigDecimal amount;
}
