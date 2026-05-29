package com.amu.amutakeout.Service;

import com.amu.amutakeout.pojo.User;

public interface UserService {
    User getByPhoneNumber(String phone);
}
