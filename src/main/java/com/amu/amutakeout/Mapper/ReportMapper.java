package com.amu.amutakeout.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface ReportMapper {
    List<Map<String, Object>> turnoverByDate(@Param("begin") LocalDate begin, @Param("end") LocalDate end);

    List<Map<String, Object>> orderCountByDate(@Param("begin") LocalDate begin, @Param("end") LocalDate end);

    Long countUsers();

    List<Map<String, Object>> salesRanking(@Param("begin") LocalDate begin, @Param("end") LocalDate end);
}
