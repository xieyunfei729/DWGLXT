package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddTrainingDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterTrainingDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Training;
import com.xyf.dwglxt.mapper.TrainingMapper;
import com.xyf.dwglxt.service.TrainingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/training")
public class TrainingController {

    @Autowired
    TrainingService trainingService;
    @Autowired
    TrainingMapper trainingMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddTrainingDto addTrainingDto) {
        ResponseResult add = trainingService.add(addTrainingDto);
        System.out.println(add);
        return add;

    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = trainingService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterTrainingDto alterTrainingDto) {
        ResponseResult result = trainingService.alter(alterTrainingDto);
        return result;
    }
//
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = trainingService.getDataById(id);
        return result;
    }
//
    @PostMapping("/list")
    public ResponseResult list() {
        LambdaQueryWrapper<Training> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Training::getxyf_training_deleted, "0");
        List<Training> activityList = trainingMapper.selectList(queryWrapper);
        return ResponseResult.okResult(activityList);
    }
}
