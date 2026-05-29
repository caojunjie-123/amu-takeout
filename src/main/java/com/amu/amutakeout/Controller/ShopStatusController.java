package com.amu.amutakeout.Controller;

import com.amu.amutakeout.pojo.Result;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class ShopStatusController {
    private static final AtomicInteger SHOP_STATUS = new AtomicInteger(1);

    @GetMapping({"/admin/shop-status", "/user/shop-status"})
    public Result getStatus() {
        return Result.success(SHOP_STATUS.get());
    }

    @PutMapping("/admin/shop-status")
    public Result setStatus(@RequestBody Map<String, Integer> body) {
        SHOP_STATUS.set(body.getOrDefault("status", 0));
        return Result.success();
    }
}
