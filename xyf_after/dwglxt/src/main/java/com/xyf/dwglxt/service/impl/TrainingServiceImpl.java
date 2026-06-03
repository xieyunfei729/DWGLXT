package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddTrainingDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterTrainingDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Training;
import com.xyf.dwglxt.mapper.TrainingMapper;
import com.xyf.dwglxt.service.TrainingService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service("TrainingService")
public class TrainingServiceImpl extends ServiceImpl<TrainingMapper, Training> implements TrainingService {

    @Autowired
    TrainingMapper trainingMapper;

    @Override
    public ResponseResult add(AddTrainingDto addTrainingDto) {
        Training training = new Training();
        BeanUtils.copyProperties(addTrainingDto, training);
        training.setxyf_training_create_time(new Date());
        boolean res = save(training);
        if (res) {
            return ResponseResult.okResult(training);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterTrainingDto alterTrainingDto) {
        Training training = new Training();

        BeanUtils.copyProperties(alterTrainingDto, training);
        if(updateById(training)){
            return ResponseResult.okResult(training);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Training aClass = getById(id);
        aClass.setxyf_training_deleted("1");
        aClass.setxyf_training_deleted_time(new Date());
        if(updateById(aClass)){
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getDataById(Long id) {
        Training training = getById(id);
        if (!training.getxyf_training_deleted().equals("1")) {
            return ResponseResult.okResult(training);
        }
        return ResponseResult.errorResult();
    }


}
