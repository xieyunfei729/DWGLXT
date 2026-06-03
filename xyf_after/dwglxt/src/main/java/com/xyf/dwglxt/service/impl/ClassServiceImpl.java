package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddAssessDto;
import com.xyf.dwglxt.domain.Dto.Add.AddClassDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterAssessDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterClassDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Assess;
import com.xyf.dwglxt.domain.entity.Class;
import com.xyf.dwglxt.mapper.AssessMapper;
import com.xyf.dwglxt.mapper.ClassMapper;
import com.xyf.dwglxt.service.AssessService;
import com.xyf.dwglxt.service.ClassService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service("ClassService")
public class ClassServiceImpl extends ServiceImpl<ClassMapper, Class> implements ClassService {

    @Autowired
    ClassMapper classMapper;

    @Override
    public ResponseResult add(AddClassDto addClassDto) {
        Class aClass = new Class();
        BeanUtils.copyProperties(addClassDto, aClass);
        aClass.setxyf_class_create_time(new Date());
        boolean res = save(aClass);
        if (res) {
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterClassDto alterClassDto) {
        Class aClass = new Class();

        BeanUtils.copyProperties(alterClassDto, aClass);
        if(updateById(aClass)){
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Class aClass = getById(id);
        aClass.setxyf_class_deleted("1");
        aClass.setxyf_class_deleted_time(new Date());
        if(updateById(aClass)){
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getClassById(Long id) {
        Class aClass = getById(id);
        if (!aClass.getxyf_class_deleted().equals("1")) {
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }
}
