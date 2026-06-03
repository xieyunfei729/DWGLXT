package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddAssessDto;
import com.xyf.dwglxt.domain.Dto.Add.AddClassDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterAssessDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterClassDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Assess;
import com.xyf.dwglxt.domain.entity.Class;
import com.xyf.dwglxt.mapper.ClassMapper;
import com.xyf.dwglxt.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/class")
public class ClassController {
    @Autowired
    ClassService classService;
    @Autowired
    ClassMapper classMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddClassDto addClassDto) {
        ResponseResult add = classService.add(addClassDto);
        return add;

    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = classService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterClassDto alterClassDto) {
        ResponseResult result = classService.alter(alterClassDto);
        return result;
    }
    //
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = classService.getClassById(id);
        return result;
    }
    //
    @PostMapping("/list")
    public ResponseResult list() {
        LambdaQueryWrapper<Class> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Class::getxyf_class_deleted, "0");
        List<Class> list = classMapper.selectList(queryWrapper);
        return ResponseResult.okResult(list);
    }
}
