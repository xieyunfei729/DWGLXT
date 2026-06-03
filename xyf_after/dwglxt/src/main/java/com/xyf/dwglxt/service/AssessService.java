package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddActivityDto;
import com.xyf.dwglxt.domain.Dto.Add.AddAssessDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterActivityDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterAssessDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Activity;
import com.xyf.dwglxt.domain.entity.Assess;

public interface AssessService extends IService<Assess> {
    ResponseResult add(AddAssessDto addAssessDto);

    ResponseResult alter(AlterAssessDto alterAssessDto);

    ResponseResult deleteById(Long id);

    ResponseResult getAssessById(Long id);
}
