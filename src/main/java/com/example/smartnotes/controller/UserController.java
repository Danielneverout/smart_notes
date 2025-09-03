package com.example.smartnotes.controller;

import com.example.smartnotes.common.Result;
import com.example.smartnotes.dto.UserCreateDTO;
import com.example.smartnotes.entity.User;
import com.example.smartnotes.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@Tag(name = "用户管理", description = "用户注册、查询等操作")  // 类级别的API说明
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    @Operation(summary = "创建新用户", description = "通过用户名、密码等信息注册新用户")  // 方法级别的API说明
    public Result<User> createUser(@Valid @RequestBody UserCreateDTO userDTO) {
        User user = userService.createUser(userDTO);
        return Result.success(user);
    }
}