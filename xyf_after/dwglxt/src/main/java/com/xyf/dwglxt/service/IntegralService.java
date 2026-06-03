package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddClassDto;
import com.xyf.dwglxt.domain.Dto.Add.AddIntegralDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterClassDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterIntegralDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Class;
import com.xyf.dwglxt.domain.entity.Integral;

public interface IntegralService extends IService<Integral> {
    ResponseResult add(AddIntegralDto addIntegralDto);

    ResponseResult alter(AlterIntegralDto alterIntegralDto);

    ResponseResult deleteById(Long id);

    ResponseResult getDataById(Long id);
}
