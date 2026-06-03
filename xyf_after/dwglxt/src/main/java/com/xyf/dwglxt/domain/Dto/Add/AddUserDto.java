package com.xyf.dwglxt.domain.Dto.Add;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddUserDto {
    //用户名称
    private String xyf_user_username;
    //用户密码
    private String xyf_user_password;
    //用户邮箱
    private String xyf_user_email;
    //用户电话号码
    private String xyf_user_phone_number;;
}