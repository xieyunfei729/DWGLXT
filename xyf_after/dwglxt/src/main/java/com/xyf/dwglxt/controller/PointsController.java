package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddPointsDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterPointsDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Points;
import com.xyf.dwglxt.mapper.PointsMapper;
import com.xyf.dwglxt.service.PointsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/points")
public class PointsController {

    @Autowired
    PointsService pointsService;
    @Autowired
    PointsMapper pointsMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddPointsDto addPointsDto) {
        ResponseResult add = pointsService.add(addPointsDto);
        System.out.println(add);
        return add;

    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = pointsService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterPointsDto alterPointsDto) {
        ResponseResult result = pointsService.alter(alterPointsDto);
        return result;
    }
//
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = pointsService.getDataById(id);
        return result;
    }
//
    @PostMapping("/list")
    public ResponseResult list() {
        LambdaQueryWrapper<Points> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Points::getxyf_points_deleted, "0");
        List<Points> activityList = pointsMapper.selectList(queryWrapper);
        return ResponseResult.okResult(activityList);
    }
}
