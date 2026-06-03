package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddTokensDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Tokens;

public interface TokensService extends IService<Tokens> {
    ResponseResult add(AddTokensDto addTokensDto);

    ResponseResult getDataById(Long id);
}
