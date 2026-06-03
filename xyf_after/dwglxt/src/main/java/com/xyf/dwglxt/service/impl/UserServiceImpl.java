package com.xyf.dwglxt.service.impl;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddTokensDto;
import com.xyf.dwglxt.domain.Dto.Add.AddUserDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterUserDto;
import com.xyf.dwglxt.domain.Dto.Select.LoginDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.User;
import com.xyf.dwglxt.mapper.UserMapper;
import com.xyf.dwglxt.service.IntegralService;
import com.xyf.dwglxt.service.TokensService;
import com.xyf.dwglxt.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service("UserService")
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    TokensService tokensService;

    @Autowired
    UserMapper userMapper;

    @Override
    public ResponseResult register(AddUserDto addUserDto) {
        User user = new User();
        BeanUtils.copyProperties(addUserDto, user);
        user.setxyf_user_create_time(new Date());
        boolean res = save(user);
        if (res) {
            return ResponseResult.okResult(user);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterUserDto alterUserDto) {
        User user = new User();

        BeanUtils.copyProperties(alterUserDto, user);
        if(updateById(user)){
            return ResponseResult.okResult(user);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        User aClass = getById(id);
        aClass.setxyf_user_deleted("1");
        aClass.setxyf_user_deleted_time(new Date());
        if(updateById(aClass)){
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getDataById(Long id) {
        User user = getById(id);
        if (!user.getxyf_user_deleted().equals("1")) {
            return ResponseResult.okResult(user);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult login(LoginDto loginDto) {
        // 1. 参数校验
        if (loginDto == null || loginDto.getxyf_user_username() == null || loginDto.getxyf_user_password() == null) {
            return ResponseResult.errorResult();
        }

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getxyf_user_username, loginDto.getxyf_user_username());
        User user = getOne(queryWrapper);

        if (user == null) {
            return ResponseResult.errorResult();
        }

        // 4. 检查用户是否已被删除
        if ("1".equals(user.getxyf_user_deleted())) {
            return ResponseResult.errorResult();
        }

        // 5. 验证密码
        if (!loginDto.getxyf_user_password().equals(user.getxyf_user_password())) {
            return ResponseResult.errorResult();
        }

        AddTokensDto addTokensDto;
        addTokensDto = new AddTokensDto(user.getxyf_user_id());
        ResponseResult result = tokensService.add(addTokensDto);
        System.out.println(result);
        JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256("xyf")).build();
        DecodedJWT verify = jwtVerifier.verify((String) result.getData());
//        System.out.println(verify.getClaim("xyf_tokens_user_id"));
        // 6. 登录成功
        return ResponseResult.okResult(user);
    }
}
