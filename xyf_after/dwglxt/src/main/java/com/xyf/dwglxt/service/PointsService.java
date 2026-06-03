package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddPointsDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterPointsDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Points;

public interface PointsService extends IService<Points> {
    ResponseResult add(AddPointsDto addPointsDto);

    ResponseResult alter(AlterPointsDto alterPointsDto);

    ResponseResult deleteById(Long id);

    ResponseResult getDataById(Long id);
}
