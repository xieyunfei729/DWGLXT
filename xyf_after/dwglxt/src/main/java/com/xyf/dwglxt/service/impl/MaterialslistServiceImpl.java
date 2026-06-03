package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddMaterialslistDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterMaterialslistDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Materialslist;
import com.xyf.dwglxt.mapper.MaterialslistMapper;
import com.xyf.dwglxt.service.MaterialslistService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service("MaterialslistService")
public class MaterialslistServiceImpl extends ServiceImpl<MaterialslistMapper, Materialslist> implements MaterialslistService {

    @Autowired
    MaterialslistMapper materialslistMapper;

    @Override
    public ResponseResult add(AddMaterialslistDto addMaterialslistDto) {
        Materialslist materialslist = new Materialslist();
        BeanUtils.copyProperties(addMaterialslistDto, materialslist);
        boolean res = save(materialslist);
        if (res) {
            return ResponseResult.okResult(materialslist);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterMaterialslistDto alterMaterialslistDto) {
        Materialslist materialslist = new Materialslist();

        BeanUtils.copyProperties(alterMaterialslistDto, materialslist);
        if(updateById(materialslist)){
            return ResponseResult.okResult(materialslist);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Materialslist aClass = getById(id);
        aClass.setxyf_materialslist_deleted("1");
        if(updateById(aClass)){
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getDataById(Long id) {
        Materialslist materialslist = getById(id);
        if (!materialslist.getxyf_materialslist_deleted().equals("1")) {
            return ResponseResult.okResult(materialslist);
        }
        return ResponseResult.errorResult();
    }


}
