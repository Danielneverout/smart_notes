package com.example.smartnotes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "用户创建请求参数")
public class UserCreateDTO {

    @Schema(description = "用户名（唯一）", example = "zhangsan")
    private String username;

    @Schema(description = "用户密码", example = "123456")
    private String password;

    @Schema(description = "邮箱（唯一）", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "真实姓名", example = "张三")
    private String realName;
}