package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddPeriodDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterPeriodDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Period;
import com.xyf.dwglxt.mapper.PeriodMapper;
import com.xyf.dwglxt.service.PeriodService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service("PeriodService")
public class PeriodServiceImpl extends ServiceImpl<PeriodMapper, Period> implements PeriodService {

    @Autowired
    PeriodMapper periodMapper;

    @Override
    public ResponseResult add(AddPeriodDto addPeriodDto) {
        Period aPeriod = new Period();
        BeanUtils.copyProperties(addPeriodDto, aPeriod);
        aPeriod.setxyf_period_create_time(new Date());
        boolean res = save(aPeriod);
        if (res) {
            return ResponseResult.okResult(aPeriod);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterPeriodDto alterPeriodDto) {
        Period aPeriod = new Period();

        BeanUtils.copyProperties(alterPeriodDto, aPeriod);
        if(updateById(aPeriod)){
            return ResponseResult.okResult(aPeriod);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Period aPeriod = getById(id);
        aPeriod.setxyf_period_deleted("1");
        aPeriod.setxyf_period_deleted_time(new Date());
        if(updateById(aPeriod)){
            return ResponseResult.okResult(aPeriod);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getPeriodById(Long id) {
        Period aPeriod = getById(id);
        if (!aPeriod.getxyf_period_deleted().equals("1")) {
            return ResponseResult.okResult(aPeriod);
        }
        return ResponseResult.errorResult();
    }
}
