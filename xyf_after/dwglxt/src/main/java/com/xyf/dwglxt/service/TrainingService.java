package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddTrainingDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterTrainingDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Training;

public interface TrainingService extends IService<Training> {
    ResponseResult add(AddTrainingDto addTrainingDto);

    ResponseResult alter(AlterTrainingDto alterTrainingDto);

    ResponseResult deleteById(Long id);

    ResponseResult getDataById(Long id);
}
