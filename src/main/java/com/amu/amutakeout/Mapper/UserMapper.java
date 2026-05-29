package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    User getByPhoneNumber(String phone);

    User getByOpenid(String openid);

    void insert(User user);
}
