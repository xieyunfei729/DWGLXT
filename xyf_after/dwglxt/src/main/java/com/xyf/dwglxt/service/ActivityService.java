package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddActivityDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterActivityDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Activity;


public interface ActivityService extends IService<Activity> {
    ResponseResult add(AddActivityDto addActivityDto);

    ResponseResult alter(AlterActivityDto alterActivityDto);

    ResponseResult deleteById(Long id);

    ResponseResult getActivityById(Long id);
}