package com.xyf.dwglxt.domain.Dto.Select;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginDto {
    //用户名称
    private String xyf_user_username;
    //用户密码
    private String xyf_user_password;
}
