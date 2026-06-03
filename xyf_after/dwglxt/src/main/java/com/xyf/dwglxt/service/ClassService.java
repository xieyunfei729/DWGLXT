package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddClassDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterClassDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Class;

public interface ClassService extends IService<Class> {
    ResponseResult add(AddClassDto addClassDto);

    ResponseResult alter(AlterClassDto addClassDto);

    ResponseResult deleteById(Long id);

    ResponseResult getClassById(Long id);
}
