package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddLevelDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterLevelDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Level;
import com.xyf.dwglxt.mapper.LevelMapper;
import com.xyf.dwglxt.service.LevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/level")
public class LevelController {

    @Autowired
    LevelService levelService;
    @Autowired
    LevelMapper levelMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddLevelDto addLevelDto) {
        ResponseResult add = levelService.add(addLevelDto);
        System.out.println(add);
        return add;
    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = levelService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterLevelDto alterLevelDto) {
        ResponseResult result = levelService.alter(alterLevelDto);
        return result;
    }
//
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = levelService.getDataById(id);
        return result;
    }
//
    @PostMapping("/list")
    public ResponseResult list() {
        ResponseResult result = levelService.listLevels();
        return result;

    }
}
