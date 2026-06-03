package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddAssessDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterAssessDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Assess;
import com.xyf.dwglxt.mapper.AssessMapper;
import com.xyf.dwglxt.service.AssessService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service("assessService")

public class AssessServiceImpl extends ServiceImpl<AssessMapper, Assess> implements AssessService {

    @Autowired
    AssessMapper assessMapper;

    @Override
    public ResponseResult add(AddAssessDto addAssessDto) {
        Assess assess = new Assess();
        assess.setxyf_assess_create_time(new Date());
        BeanUtils.copyProperties(addAssessDto, assess);
        boolean res = save(assess);
        if (res) {
            return ResponseResult.okResult(assess);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterAssessDto alterAssessDto) {
        Assess assess = new Assess();
        BeanUtils.copyProperties(alterAssessDto, assess);
        if(updateById(assess)){
            return ResponseResult.okResult(assess);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Assess assess = getById(id);
        assess.setxyf_assess_deleted("1");
        assess.setxyf_assess_deleted_time(new Date());
        if(updateById(assess)){
            return ResponseResult.okResult(assess);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getAssessById(Long id) {
        Assess assess = getById(id);
        if (!assess.getxyf_assess_deleted().equals("1")) {
            return ResponseResult.okResult(assess);
        }
        return ResponseResult.errorResult();
    }
}
