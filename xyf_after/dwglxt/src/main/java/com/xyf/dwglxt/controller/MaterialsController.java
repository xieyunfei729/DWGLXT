package com.xyf.dwglxt.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xyf.dwglxt.domain.Dto.Add.AddIntegralDto;
import com.xyf.dwglxt.domain.Dto.Add.AddMaterialsDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterIntegralDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterMaterialsDto;
import com.xyf.dwglxt.domain.Dto.Select.SelectMaterialsDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Integral;
import com.xyf.dwglxt.domain.entity.Materials;
import com.xyf.dwglxt.domain.entity.Materialslist;
import com.xyf.dwglxt.mapper.IntegralMapper;
import com.xyf.dwglxt.mapper.MaterialsMapper;
import com.xyf.dwglxt.mapper.MaterialslistMapper;
import com.xyf.dwglxt.service.MaterialsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/materials")
public class MaterialsController {

    @Autowired
    MaterialsService materialsService;
    @Autowired
    MaterialsMapper materialsMapper;
    @Autowired
    MaterialslistMapper materialslistMapper;

    @PostMapping("/add")
    public ResponseResult add(@RequestBody AddMaterialsDto addMaterialsDto) {
        ResponseResult add = materialsService.add(addMaterialsDto);
        System.out.println(add);
        return add;

    }

    @PostMapping("/delete/{id}")
    public ResponseResult delete(@PathVariable Long id) {
        ResponseResult result = materialsService.deleteById(id);
        return result;
    }

    @PostMapping("/update")
    public ResponseResult update(@RequestBody AlterMaterialsDto alterMaterialsDto) {
        ResponseResult result = materialsService.alter(alterMaterialsDto);
        return result;
    }
//
    @PostMapping("/{id}")
    public ResponseResult detail(@PathVariable Long id) {
        ResponseResult result = materialsService.getDataById(id);
        return result;
    }
//
    @PostMapping("/list")
    public ResponseResult list(@RequestBody SelectMaterialsDto selectMaterialsDto) {
        LambdaQueryWrapper<Materials> queryWrapper = new LambdaQueryWrapper<>();
        if(selectMaterialsDto.getxyf_materials_process() != null){
            queryWrapper.eq(Materials::getxyf_materials_process, selectMaterialsDto.getxyf_materials_process());
        }
        if(selectMaterialsDto.getxyf_materials_name() != null){
            queryWrapper.like(Materials::getxyf_materials_name, selectMaterialsDto.getxyf_materials_name());
        }
        if(selectMaterialsDto.getxyf_materials_type() != null){
            queryWrapper.eq(Materials::getxyf_materials_type, selectMaterialsDto.getxyf_materials_type());
        }
        if(selectMaterialsDto.getxyf_materials_user_id() != null){
            queryWrapper.eq(Materials::getxyf_materials_user_id, selectMaterialsDto.getxyf_materials_user_id());
        }
        queryWrapper.eq(Materials::getxyf_materials_deleted, "0");
        List<Materials> materialsList = materialsMapper.selectList(queryWrapper);
        return ResponseResult.okResult(materialsList);
    }

    @PostMapping("/needlist")
    public ResponseResult needlist(@RequestBody SelectMaterialsDto selectMaterialsDto) {
        // 查询用户已经拥有的材料列表
        LambdaQueryWrapper<Materials> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Materials::getxyf_materials_process, 2);
        queryWrapper.eq(Materials::getxyf_materials_user_id, selectMaterialsDto.getxyf_materials_user_id());
        queryWrapper.eq(Materials::getxyf_materials_deleted, "0");
        List<Materials> materialsList = materialsMapper.selectList(queryWrapper);
        Set<String> existingMaterials = materialsList.stream()
                .map(Materials::getxyf_materials_name)
                .collect(Collectors.toSet());
        LambdaQueryWrapper<Materialslist> queryWrapperList = new LambdaQueryWrapper<>();
        queryWrapperList.eq(Materialslist::getxyf_materialslist_deleted, "0");
        queryWrapperList.eq(Materialslist::getxyf_materialslist_level, selectMaterialsDto.getxyf_materials_type());
        List<Materialslist> materialslistList = materialslistMapper.selectList(queryWrapperList);
        System.out.println(materialslistList);
        List<Materialslist> neededMaterials = materialslistList.stream()
                .filter(material ->
                        !existingMaterials.contains(material.getxyf_materialslist_name()))
                .collect(Collectors.toList());
        return ResponseResult.okResult(neededMaterials);
    }
}
