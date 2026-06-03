package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddUserDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterUserDto;
import com.xyf.dwglxt.domain.Dto.Select.LoginDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.User;
import com.xyf.dwglxt.mapper.UserMapper;
import com.xyf.dwglxt.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;
    @Autowired
    UserMapper userMapper;

    @PostMapping("/register")
    public ResponseResult register(@RequestBody AddUserDto addUserDto) {
        ResponseResult result = userService.register(addUserDto);
        return result;
    }

    @PostMapping("/login")
    public ResponseResult login(@RequestBody LoginDto loginDto) {
        ResponseResult result = userService.login(loginDto);
        return result;
    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = userService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterUserDto alterUserDto) {
        ResponseResult result = userService.alter(alterUserDto);
        return result;
    }
//
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = userService.getDataById(id);
        return result;
    }
//
    @PostMapping("/list")
    public ResponseResult list() {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getxyf_user_deleted, "0");
        List<User> activityList = userMapper.selectList(queryWrapper);
        return ResponseResult.okResult(activityList);
    }
}
