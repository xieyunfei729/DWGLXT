package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddUserDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterUserDto;
import com.xyf.dwglxt.domain.Dto.Select.LoginDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.User;

public interface UserService extends IService<User> {
    ResponseResult register(AddUserDto addUserDto);

    ResponseResult alter(AlterUserDto alterUserDto);

    ResponseResult deleteById(Long id);

    ResponseResult getDataById(Long id);

    ResponseResult login(LoginDto loginDto);
}
