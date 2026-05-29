package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Context.BaseContext;
import com.amu.amutakeout.Mapper.DishMapper;
import com.amu.amutakeout.Mapper.ShoppingCartMapper;
import com.amu.amutakeout.Mapper.SetMealMapper;
import com.amu.amutakeout.pojo.Dish;
import com.amu.amutakeout.pojo.Result;
import com.amu.amutakeout.pojo.SetMeal;
import com.amu.amutakeout.pojo.ShoppingCart;
import com.amu.amutakeout.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/user/cart-items")
public class UserCartController {
    @Autowired
    private ShoppingCartMapper shoppingCartMapper;
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private SetMealMapper setMealMapper;
    @Autowired
    private OrderService orderService;

    @GetMapping
    public Result list() {
        return Result.success(shoppingCartMapper.listByUserId(currentUserId()));
    }

    @PostMapping
    public Result add(@RequestBody ShoppingCart item) {
        Long userId = currentUserId();
        item.setUserId(userId);

        ShoppingCart existing = shoppingCartMapper.getSameItem(item);
        if (existing != null) {
            shoppingCartMapper.incrementNumber(existing.getId(), userId);
            return Result.success();
        }

        item.setNumber(1);
        item.setAmount(resolveAmount(item));
        shoppingCartMapper.insert(item);
        return Result.success(item);
    }

    @PatchMapping("/{id}/quantity")
    public Result updateQuantity(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        Long userId = currentUserId();
        Integer number = body.getOrDefault("number", 0);
        if (number <= 0) {
            shoppingCartMapper.deleteByIdAndUserId(id, userId);
        } else {
            shoppingCartMapper.updateNumber(id, userId, number);
        }
        return Result.success();
    }

    @DeleteMapping
    public Result clean() {
        shoppingCartMapper.cleanByUserId(currentUserId());
        return Result.success();
    }

    @PostMapping("/batches")
    public Result repeat(@RequestBody Map<String, Long> body) {
        orderService.repeatOrder(body.get("sourceOrderId"));
        return Result.success();
    }

    private BigDecimal resolveAmount(ShoppingCart item) {
        if (item.getDishId() != null) {
            Dish dish = dishMapper.getById(item.getDishId());
            return BigDecimal.valueOf(dish == null || dish.getPrice() == null ? 0 : dish.getPrice());
        }
        if (item.getSetmealId() != null) {
            SetMeal setMeal = setMealMapper.query(item.getSetmealId());
            return BigDecimal.valueOf(setMeal == null || setMeal.getPrice() == null ? 0 : setMeal.getPrice());
        }
        return BigDecimal.ZERO;
    }

    private Long currentUserId() {
        Long userId = BaseContext.getCurrentId();
        if (userId == null) {
            throw new RuntimeException("用户未登录");
        }
        return userId;
    }
}
