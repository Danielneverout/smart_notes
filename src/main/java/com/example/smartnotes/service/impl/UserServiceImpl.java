package com.example.smartnotes.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.smartnotes.dto.UserCreateDTO;
import com.example.smartnotes.entity.User;
import com.example.smartnotes.mapper.UserMapper;
import com.example.smartnotes.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {



    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User createUser(UserCreateDTO userDTO) {
        // 1. DTO转换为实体对象
        User user = new User();
        BeanUtils.copyProperties(userDTO, user); // 复制同名属性

        // 2. 业务处理（加密、默认值等）
        user.setPassword(passwordEncoder.encode(userDTO.getPassword())); // 密码加密
        user.setStatus(1); // 设置默认状态为正常

        // 3. 调用Mapper层保存到数据库
        save(user); // MyBatis-Plus提供的保存方法

        return user;
    }
}
    