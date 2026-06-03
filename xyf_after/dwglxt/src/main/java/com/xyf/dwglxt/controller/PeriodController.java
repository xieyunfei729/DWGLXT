package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddPeriodDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterPeriodDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Period;
import com.xyf.dwglxt.mapper.PeriodMapper;
import com.xyf.dwglxt.service.PeriodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/period")
public class PeriodController {
    @Autowired
    PeriodService periodService;
    @Autowired
    PeriodMapper periodMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddPeriodDto addPeriodDto) {
        ResponseResult add = periodService.add(addPeriodDto);
        return add;
    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = periodService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterPeriodDto alterPeriodDto) {
        ResponseResult result = periodService.alter(alterPeriodDto);
        return result;
    }
    //
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = periodService.getPeriodById(id);
        return result;
    }
    //
    @PostMapping("/list")
    public ResponseResult list() {
        LambdaQueryWrapper<Period> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Period::getxyf_period_deleted, "0");
        List<Period> list = periodMapper.selectList(queryWrapper);
        return ResponseResult.okResult(list);
    }
}
