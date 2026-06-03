package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddIntegralDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterIntegralDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Integral;
import com.xyf.dwglxt.mapper.IntegralMapper;
import com.xyf.dwglxt.service.IntegralService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service("IntegralService")
public class IntegralServiceImpl extends ServiceImpl<IntegralMapper, Integral> implements IntegralService {

    @Autowired
    IntegralMapper integralMapper;

    @Override
    public ResponseResult add(AddIntegralDto addIntegralDto) {
        Integral integral = new Integral();
        BeanUtils.copyProperties(addIntegralDto, integral);
        integral.setxyf_integral_create_time(new Date());
        boolean res = save(integral);
        if (res) {
            return ResponseResult.okResult(integral);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterIntegralDto alterIntegralDto) {
        Integral integral = new Integral();

        BeanUtils.copyProperties(alterIntegralDto, integral);
        if(updateById(integral)){
            return ResponseResult.okResult(integral);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Integral aClass = getById(id);
        aClass.setxyf_integral_deleted("1");
        aClass.setxyf_integral_deleted_time(new Date());
        if(updateById(aClass)){
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getDataById(Long id) {
        Integral integral = getById(id);
        if (!integral.getxyf_integral_deleted().equals("1")) {
            return ResponseResult.okResult(integral);
        }
        return ResponseResult.errorResult();
    }


}
