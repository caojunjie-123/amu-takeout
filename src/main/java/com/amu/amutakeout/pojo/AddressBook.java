package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressBook {
    private Long id;
    private Long userId;
    private String consignee;
    private Integer sex;
    private String phone;
    private String detail;
    private Integer isDefault;
    private String label;
}
