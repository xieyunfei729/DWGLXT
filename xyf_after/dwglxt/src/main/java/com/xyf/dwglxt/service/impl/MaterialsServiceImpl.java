package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddIntegralDto;
import com.xyf.dwglxt.domain.Dto.Add.AddMaterialsDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterIntegralDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterMaterialsDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Integral;
import com.xyf.dwglxt.domain.entity.Materials;
import com.xyf.dwglxt.mapper.ClassMapper;
import com.xyf.dwglxt.mapper.IntegralMapper;
import com.xyf.dwglxt.mapper.MaterialsMapper;
import com.xyf.dwglxt.service.IntegralService;
import com.xyf.dwglxt.service.MaterialsService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service("MaterialsService")
public class MaterialsServiceImpl extends ServiceImpl<MaterialsMapper, Materials> implements MaterialsService {

    @Autowired
    ClassMapper classMapper;

    @Override
    public ResponseResult add(AddMaterialsDto addMaterialsDto) {
        Materials materials = new Materials();
        BeanUtils.copyProperties(addMaterialsDto, materials);
        materials.setxyf_materials_process(0L);
        materials.setxyf_materials_create_time(new Date());
        boolean res = save(materials);
        if (res) {
            return ResponseResult.okResult(materials);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterMaterialsDto alterMaterialsDto) {
        Materials materials = new Materials();
        BeanUtils.copyProperties(alterMaterialsDto, materials);
        if(updateById(materials)){
            return ResponseResult.okResult(materials);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Materials data = getById(id);
        data.setxyf_materials_deleted("1");
        data.setxyf_materials_deleted_time(new Date());
        if(updateById(data)){
            return ResponseResult.okResult(data);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getDataById(Long id) {
        Materials data = getById(id);
        if (!data.getxyf_materials_deleted().equals("1")) {
            return ResponseResult.okResult(data);
        }
        return ResponseResult.errorResult();
    }


}
