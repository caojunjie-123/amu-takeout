package com.amu.amutakeout.pojo;

import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Emp {
    private Long id;
    private String username;
    private String password;
    private String name;
    private String phone;
    private short gender;
    private String idNumber;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String image;
//    private Long createUserId;
//    private Long updateUserId;
}
