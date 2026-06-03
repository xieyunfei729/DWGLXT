package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddLevelDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterLevelDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Level;

public interface LevelService extends IService<Level> {
    ResponseResult add(AddLevelDto addLevelDto);

    ResponseResult alter(AlterLevelDto alterLevelDto);

    ResponseResult deleteById(Long id);

    ResponseResult getDataById(Long id);

    ResponseResult listLevels();
}
