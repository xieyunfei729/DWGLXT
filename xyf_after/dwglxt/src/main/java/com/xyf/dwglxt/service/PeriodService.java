package com.xyf.dwglxt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xyf.dwglxt.domain.Dto.Add.AddPeriodDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterPeriodDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Period;

public interface PeriodService extends IService<Period> {
    ResponseResult add(AddPeriodDto addPeriodDto);

    ResponseResult alter(AlterPeriodDto addPeriodDto);

    ResponseResult deleteById(Long id);

    ResponseResult getPeriodById(Long id);
}
