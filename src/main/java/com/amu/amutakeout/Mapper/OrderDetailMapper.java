package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.OrderDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderDetailMapper {
    List<OrderDetail> getByOrderId(Long id);

    void insertBatch(@Param("orderDetails") List<OrderDetail> orderDetails);
}
