package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Mapper.ReportMapper;
import com.amu.amutakeout.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin")
public class ReportController {
    @Autowired
    private ReportMapper reportMapper;

    @GetMapping("/reports/turnover")
    public Result turnover(@RequestParam(required = false) LocalDate begin,
                           @RequestParam(required = false) LocalDate end) {
        DateRange range = range(begin, end);
        Map<String, Object> data = new HashMap<>();
        data.put("dateList", joinDates(range));
        data.put("turnoverList", joinValues(range, reportMapper.turnoverByDate(range.begin, range.end)));
        return Result.success(data);
    }

    @GetMapping("/reports/users")
    public Result users(@RequestParam(required = false) LocalDate begin,
                        @RequestParam(required = false) LocalDate end) {
        DateRange range = range(begin, end);
        Long total = reportMapper.countUsers();
        String totalList = range.dates().stream().map(date -> String.valueOf(total)).collect(Collectors.joining(","));
        Map<String, Object> data = new HashMap<>();
        data.put("dateList", joinDates(range));
        data.put("totalUserList", totalList);
        data.put("newUserList", range.dates().stream().map(date -> "0").collect(Collectors.joining(",")));
        return Result.success(data);
    }

    @GetMapping("/reports/orders")
    public Result orders(@RequestParam(required = false) LocalDate begin,
                         @RequestParam(required = false) LocalDate end) {
        DateRange range = range(begin, end);
        Map<String, Object> data = new HashMap<>();
        data.put("dateList", joinDates(range));
        data.put("orderCountList", joinValues(range, reportMapper.orderCountByDate(range.begin, range.end)));
        return Result.success(data);
    }

    @GetMapping("/reports/sales-rankings")
    public Result salesRanking(@RequestParam(required = false) LocalDate begin,
                               @RequestParam(required = false) LocalDate end) {
        DateRange range = range(begin, end);
        List<Map<String, Object>> rows = reportMapper.salesRanking(range.begin, range.end);
        Map<String, Object> data = new HashMap<>();
        data.put("nameList", rows.stream().map(row -> String.valueOf(row.get("name"))).collect(Collectors.joining(",")));
        data.put("numberList", rows.stream().map(row -> String.valueOf(row.get("number"))).collect(Collectors.joining(",")));
        return Result.success(data);
    }

    @GetMapping("/report-files")
    public ResponseEntity<byte[]> export(@RequestParam(required = false) LocalDate begin,
                                         @RequestParam(required = false) LocalDate end) {
        DateRange range = range(begin, end);
        String csv = "begin,end\n" + range.begin + "," + range.end + "\n";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("text", "csv", StandardCharsets.UTF_8));
        headers.setContentDisposition(ContentDisposition.attachment().filename("report.csv").build());
        return ResponseEntity.ok().headers(headers).body(csv.getBytes(StandardCharsets.UTF_8));
    }

    private DateRange range(LocalDate begin, LocalDate end) {
        LocalDate actualEnd = end == null ? LocalDate.now() : end;
        LocalDate actualBegin = begin == null ? actualEnd.minusDays(6) : begin;
        return new DateRange(actualBegin, actualEnd);
    }

    private String joinDates(DateRange range) {
        return range.dates().stream().map(LocalDate::toString).collect(Collectors.joining(","));
    }

    private String joinValues(DateRange range, List<Map<String, Object>> rows) {
        Map<String, Object> byDate = rows.stream()
                .collect(Collectors.toMap(row -> String.valueOf(row.get("reportDate")), row -> row.get("value")));
        return range.dates().stream()
                .map(date -> formatNumber(byDate.get(date.toString())))
                .collect(Collectors.joining(","));
    }

    private String formatNumber(Object value) {
        if (value == null) {
            return "0";
        }
        if (value instanceof BigDecimal decimal) {
            return decimal.stripTrailingZeros().toPlainString();
        }
        return String.valueOf(value);
    }

    private record DateRange(LocalDate begin, LocalDate end) {
        List<LocalDate> dates() {
            return begin.datesUntil(end.plusDays(1)).toList();
        }
    }
}
