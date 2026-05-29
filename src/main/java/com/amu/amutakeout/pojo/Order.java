package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private Long id;
    private String number;
    private Integer status;
    private String consignee;
    private String address;
    private String remark;
    private String phone;
    private Long userId;
    private Long addressBookId;
    private BigDecimal amount;
    private Integer payStatus;
    private LocalDateTime orderTime;
    private List<OrderDetail> orderDetails;
    private Integer payMethod;
    private Integer tablewareNumber;

}
