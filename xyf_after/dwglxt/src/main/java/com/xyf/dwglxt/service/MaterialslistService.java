package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddMaterialslistDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterMaterialslistDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Materialslist;

public interface MaterialslistService extends IService<Materialslist> {
    ResponseResult add(AddMaterialslistDto addMaterialslistDto);

    ResponseResult alter(AlterMaterialslistDto alterMaterialslistDto);

    ResponseResult deleteById(Long id);

    ResponseResult getDataById(Long id);
}
