package com.example.smartnotes.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.smartnotes.dto.UserCreateDTO;
import com.example.smartnotes.entity.User;

public interface UserService extends IService<User> {
    /**
     * 创建新用户
     * @param userDto 用户信息
     * @return 创建成功的用户信息
     */
    User createUser(UserCreateDTO userDto);
}
    