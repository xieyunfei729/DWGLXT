package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddActivityDto;
import com.xyf.dwglxt.domain.Dto.Add.AddIntegralDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterActivityDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterIntegralDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Activity;
import com.xyf.dwglxt.domain.entity.Integral;
import com.xyf.dwglxt.mapper.ActivityMapper;
import com.xyf.dwglxt.mapper.IntegralMapper;
 import com.xyf.dwglxt.service.IntegralService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/integral")
public class IntegralController {

    @Autowired
    IntegralService integralService;
    @Autowired
    IntegralMapper integralMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddIntegralDto addIntegralDto) {
        ResponseResult add = integralService.add(addIntegralDto);
        System.out.println(add);
        return add;

    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = integralService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterIntegralDto alterIntegralDto) {
        ResponseResult result = integralService.alter(alterIntegralDto);
        return result;
    }
//
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = integralService.getDataById(id);
        return result;
    }
//
    @PostMapping("/list")
    public ResponseResult list() {
        LambdaQueryWrapper<Integral> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Integral::getxyf_integral_deleted, "0");
        List<Integral> activityList = integralMapper.selectList(queryWrapper);
        return ResponseResult.okResult(activityList);
    }
}
