package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddIntegralDto;
import com.xyf.dwglxt.domain.Dto.Add.AddMaterialsDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterIntegralDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterMaterialsDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Integral;
import com.xyf.dwglxt.domain.entity.Materials;

public interface MaterialsService extends IService<Materials> {
    ResponseResult add(AddMaterialsDto addMaterialsDto);

    ResponseResult alter(AlterMaterialsDto alterMaterialsDto);

    ResponseResult deleteById(Long id);

    ResponseResult getDataById(Long id);
}
