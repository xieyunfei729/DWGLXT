//package com.xyf.dwglxt.utils;
//
//import com.auth0.jwt.JWT;
//import com.auth0.jwt.algorithms.Algorithm;
//import com.xyf.dwglxt.domain.ResponseResult;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Lazy;
//import org.springframework.stereotype.Component;
//import com.xyf.dwglxt.domain.entity.Tokens;
//import com.xyf.dwglxt.service.TokensService;
//
//import java.util.Calendar;
//import java.util.Date;
//import java.util.List;
//import java.util.UUID;
//
//
///**
// * @author FIMMLP@(￣︶￣ʃ❤ƪ)
// * Create by 2024/9/4 20:36
// * @version 1.0
// */
//
//@Component
//public class JwtUtil {
//
//    @Value("${jwt.secret}")
//    private String secretKey;
//
//    @Value("${jwt.size}")
//    private Long size;
//
//    @Autowired
//    @Lazy
//    private TokensService tokensService;
//
//    public String generateToken(Long userId, Long time) {
//
//        String tokenId = UUID.randomUUID().toString();
//
//        Calendar instance = Calendar.getInstance();
//        instance.add(Calendar.DATE,7);
//        String token = JWT.create()
//                .withClaim("xyf_tokens_user_id", userId)
//                .withClaim("xyf_tokens_create_time", new Date())
//                .withExpiresAt(instance.getTime()) // 指定令牌的过期时间
//                .sign(Algorithm.HMAC256("xyf"));//签名
////        ResponseResult tokens = tokensService.getDataById(userId);
////        if(tokens != null){
////            // 如果存在token，删除
////            tokensService.deleted(tokens);
////
////        }
//
//
//
//        String token = Jwts.builder()
//                .setId(tokenId)
//                .setSubject(String.valueOf(userId))
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + time))
//                .signWith(SignatureAlgorithm.HS256, secretKey)
//                .compact();
//
//        List<Tokens> tokens = tokensService.getDataById(userId);
//
//        if (tokens.size() >= size) {
//
//            Tokens firstToken = tokens.get(0);
//
//            tokensService.deleted(firstToken);
//        }
//
//        AddTokenDto addTokenDto = new AddTokenDto();
//        addTokenDto.setUserId(userId);
//        addTokenDto.setTokenkey(token);
//        tokensService.add(addTokenDto);
//
//        return token;
//    }
//
//    public Claims parseToken(String token) {
//
//        try {
//            Long userId = Long.valueOf(getUserIdFromToken(token));
//
//            List<Tokens> tokens = tokensService.findByUserId(userId);
//
//            Boolean findTokens = true;
//
//            for(Tokens i : tokens){
//                if(i.getTokenkey().equals(token)){
//                    findTokens = false;
//                    break;
//                }
//            }
//
//            if (userId == null || tokens == null || findTokens) {
//                return null;
//            }
//
//            return Jwts.parser()
//                    .setSigningKey(secretKey)
//                    .build()
//                    .parseClaimsJws(token)
//                    .getBody();
//        } catch (JwtException e) {
//            return null;
//        }
//    }
//
//    public String getUserIdFromToken(String token) {
//
//        try {
//            if(tokensService.findByToken(token) == null){
//                return null;
//            }
//
//            Claims claims = Jwts.parser()
//                    .setSigningKey(secretKey)
//                    .build()
//                    .parseClaimsJws(token)
//                    .getBody();
//            return claims.getSubject();
//        } catch (JwtException e) {
//            return null;
//        }
//    }
//}