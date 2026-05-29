package com.amu.amutakeout.Controller;

import com.amu.amutakeout.JWTutils.JwtUtil;
import com.amu.amutakeout.Mapper.UserMapper;
import com.amu.amutakeout.Service.UserService;
import com.amu.amutakeout.pojo.LoginVO;
import com.amu.amutakeout.pojo.Result;
import com.amu.amutakeout.pojo.User;
import com.amu.amutakeout.pojo.UserLoginDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user/tokens")
public class UserLoginController {
    @Value("${sky.jwt.user-secret-key}")
    private String userSecretKey;

    @Value("${sky.jwt.user-ttl}")
    private Long userTtl;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMapper userMapper;

    @PostMapping
    public Result login(@RequestBody UserLoginDTO dto) {
        User user;
        if (dto.getPhone() != null && !dto.getPhone().isEmpty()) {
            user = userService.getByPhoneNumber(dto.getPhone());
        } else {
            String openid = dto.getCode() == null || dto.getCode().isEmpty() ? "mock-openid" : dto.getCode();
            user = userMapper.getByOpenid(openid);
            if (user == null) {
                user = new User();
                user.setOpenid(openid);
                user.setName("用户");
                userMapper.insert(user);
            }
        }
        if (user == null) {
            return Result.error("用户不存在");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());

        String token = JwtUtil.createJWT(userSecretKey, userTtl, claims);

        return Result.success(new LoginVO(user.getId(), user.getName(), token));

    }
}
