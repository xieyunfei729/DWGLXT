package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddMaterialslistDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterMaterialslistDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Materialslist;
import com.xyf.dwglxt.mapper.MaterialslistMapper;
import com.xyf.dwglxt.service.MaterialslistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/materialslist")
public class MaterialslistController {

    @Autowired
    MaterialslistService materialslistService;
    @Autowired
    MaterialslistMapper materialslistMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddMaterialslistDto addMaterialslistDto) {
        ResponseResult add = materialslistService.add(addMaterialslistDto);
        System.out.println(add);
        return add;

    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = materialslistService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterMaterialslistDto alterMaterialslistDto) {
        ResponseResult result = materialslistService.alter(alterMaterialslistDto);
        return result;
    }
//
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = materialslistService.getDataById(id);
        return result;
    }
//
    @PostMapping("/list")
    public ResponseResult list() {
        LambdaQueryWrapper<Materialslist> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Materialslist::getxyf_materialslist_deleted, "0");
        List<Materialslist> materialslistList = materialslistMapper.selectList(queryWrapper);
        return ResponseResult.okResult(materialslistList);
    }
}
