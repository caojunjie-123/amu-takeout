package com.amu.amutakeout.Controller;

import com.amu.amutakeout.Context.BaseContext;
import com.amu.amutakeout.Mapper.AddressBookMapper;
import com.amu.amutakeout.pojo.AddressBook;
import com.amu.amutakeout.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserAddressController {
    @Autowired
    private AddressBookMapper addressBookMapper;

    @GetMapping("/addresses")
    public Result list() {
        return Result.success(addressBookMapper.listByUserId(currentUserId()));
    }

    @PostMapping("/addresses")
    public Result create(@RequestBody AddressBook addressBook) {
        addressBook.setUserId(currentUserId());
        if (addressBook.getIsDefault() == null) {
            addressBook.setIsDefault(0);
        }
        if (addressBook.getIsDefault() == 1) {
            addressBookMapper.clearDefault(addressBook.getUserId());
        }
        addressBookMapper.insert(addressBook);
        return Result.success(addressBook);
    }

    @GetMapping("/addresses/{id}")
    public Result get(@PathVariable Long id) {
        return Result.success(addressBookMapper.getByIdAndUserId(id, currentUserId()));
    }

    @PutMapping("/addresses/{id}")
    public Result update(@PathVariable Long id, @RequestBody AddressBook addressBook) {
        addressBook.setId(id);
        addressBook.setUserId(currentUserId());
        if (addressBook.getIsDefault() != null && addressBook.getIsDefault() == 1) {
            addressBookMapper.clearDefault(addressBook.getUserId());
        }
        addressBookMapper.update(addressBook);
        return Result.success();
    }

    @DeleteMapping("/addresses/{id}")
    public Result delete(@PathVariable Long id) {
        addressBookMapper.deleteByIdAndUserId(id, currentUserId());
        return Result.success();
    }

    @GetMapping("/default-address")
    public Result getDefault() {
        return Result.success(addressBookMapper.getDefaultByUserId(currentUserId()));
    }

    @PutMapping("/default-address")
    public Result setDefault(@RequestBody Map<String, Long> body) {
        Long userId = currentUserId();
        Long addressId = body.get("addressId");
        addressBookMapper.clearDefault(userId);
        addressBookMapper.setDefault(addressId, userId);
        return Result.success();
    }

    private Long currentUserId() {
        Long userId = BaseContext.getCurrentId();
        if (userId == null) {
            throw new RuntimeException("用户未登录");
        }
        return userId;
    }
}
