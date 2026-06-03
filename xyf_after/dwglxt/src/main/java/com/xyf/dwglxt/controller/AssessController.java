package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddActivityDto;
import com.xyf.dwglxt.domain.Dto.Add.AddAssessDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterActivityDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterAssessDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Activity;
import com.xyf.dwglxt.domain.entity.Assess;
import com.xyf.dwglxt.mapper.ActivityMapper;
import com.xyf.dwglxt.mapper.AssessMapper;
import com.xyf.dwglxt.service.ActivityService;
import com.xyf.dwglxt.service.AssessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assess")
public class AssessController {
    @Autowired
    AssessService assessService;
    @Autowired
    AssessMapper assessMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddAssessDto addAssessDto) {
        ResponseResult add = assessService.add(addAssessDto);
        System.out.println(add);
        return add;

    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = assessService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterAssessDto alterAssessDto) {
        ResponseResult result = assessService.alter(alterAssessDto);
        return result;
    }
    //
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {

        ResponseResult result = assessService.getAssessById(id);
        return result;
    }
    //
    @PostMapping("/list")
    public ResponseResult list() {
        LambdaQueryWrapper<Assess> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Assess::getxyf_assess_deleted, "0");
        List<Assess> activityList = assessMapper.selectList(queryWrapper);
        return ResponseResult.okResult(activityList);
    }
}
