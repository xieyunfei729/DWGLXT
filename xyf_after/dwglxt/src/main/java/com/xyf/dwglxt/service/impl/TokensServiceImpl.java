package com.xyf.dwglxt.service.impl;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddTokensDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Tokens;
import com.xyf.dwglxt.mapper.TokensMapper;
import com.xyf.dwglxt.service.TokensService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;

@Service("TokensService")
public class TokensServiceImpl extends ServiceImpl<TokensMapper, Tokens> implements TokensService {

    @Autowired
    TokensMapper tokensMapper;

    @Override
    public ResponseResult add(AddTokensDto addTokensDto) {
        Calendar instance = Calendar.getInstance();
        instance.add(Calendar.DATE,7);

        String token = JWT.create()
        .withClaim("xyf_tokens_user_id", addTokensDto.getxyf_tokens_user_id())  //payload
        .withExpiresAt(instance.getTime()) // 指定令牌的过期时间
        .sign(Algorithm.HMAC256("xyf"));//签名

        if(token != null){
            return  ResponseResult.okResult(token);
        }
        else {
            return ResponseResult.errorResult(500, "令牌生成失败");
        }
    }
    //    Calendar instance = Calendar.getInstance();
//    // 20秒后令牌token失效
//        instance.add(Calendar.SECOND,20);
//
//    String token = JWT.create()
//            .withHeader(map) // header可以不写，因为默认值就是它
//            .withClaim("userId", 21)  //payload
//            .withClaim("username", "xiaoshuang")
//            .withExpiresAt(instance.getTime()) // 指定令牌的过期时间
//            .sign(Algorithm.HMAC256("XIAOSHUANG"));//签名
//————————————————

//    @Override
//    public ResponseResult deleteById(Long id) {
//        Tokens atokens = getById(id);
//        atokens.setxyf_tokens_deleted("1");
//        if(updateById(atokens)){
//            return ResponseResult.okResult(atokens);
//        }
//        return ResponseResult.errorResult();
//    }





    @Override
    public ResponseResult getDataById(Long id) {
        Tokens tokens = getById(id);
        if (!tokens.getxyf_tokens_deleted().equals("1")) {
            return ResponseResult.okResult(tokens);
        }
        return ResponseResult.errorResult(200,"登录已经过期");
    }


}
