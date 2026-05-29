package com.amu.amutakeout.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryParam {
    private Integer page=1;
     private Integer pageSize=10;
     private Long id;
     private String name;
     private String idNumber;

}
