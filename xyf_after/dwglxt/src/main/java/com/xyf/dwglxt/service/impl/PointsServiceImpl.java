package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddPointsDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterPointsDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Points;
import com.xyf.dwglxt.mapper.PointsMapper;
import com.xyf.dwglxt.service.PointsService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service("PointsService")
public class PointsServiceImpl extends ServiceImpl<PointsMapper, Points> implements PointsService {

    @Autowired
    PointsMapper pointsMapper;

    @Override
    public ResponseResult add(AddPointsDto addPointsDto) {
        Points points = new Points();
        BeanUtils.copyProperties(addPointsDto, points);
        points.setxyf_points_create_time(new Date());
        boolean res = save(points);
        if (res) {
            return ResponseResult.okResult(points);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterPointsDto alterPointsDto) {
        Points points = new Points();

        BeanUtils.copyProperties(alterPointsDto, points);
        if(updateById(points)){
            return ResponseResult.okResult(points);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Points aClass = getById(id);
        aClass.setxyf_points_deleted("1");
        aClass.setxyf_points_deleted_time(new Date());
        if(updateById(aClass)){
            return ResponseResult.okResult(aClass);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getDataById(Long id) {
        Points points = getById(id);
        if (!points.getxyf_points_deleted().equals("1")) {
            return ResponseResult.okResult(points);
        }
        return ResponseResult.errorResult();
    }


}
