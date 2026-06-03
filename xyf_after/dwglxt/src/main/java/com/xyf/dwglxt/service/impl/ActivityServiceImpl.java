package com.xyf.dwglxt.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddActivityDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterActivityDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Activity;
import com.xyf.dwglxt.mapper.ActivityMapper;
import com.xyf.dwglxt.service.ActivityService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;

/**
 * @author Eric
 * @date 2023-08-01 15:42
 */
@Service("activityService")
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {
    @Autowired
    ActivityMapper activityMapper;

    @Override
    public ResponseResult add(AddActivityDto addActivityDto) {
        Activity activity = new Activity();
        BeanUtils.copyProperties(addActivityDto, activity);
        activity.setxyf_activity_id(0L);
        activity.setxyf_activity_create_time(new Date());
        boolean result = this.save(activity);
        if (result) {
            return ResponseResult.okResult(activity);
        } else {
            return ResponseResult.errorResult();
        }
    }

    @Override
    public ResponseResult alter(AlterActivityDto alterActivityDto) {
        Activity activity = new Activity();
        BeanUtils.copyProperties(alterActivityDto, activity);
        boolean result = updateById(activity);
        if (result) {
            return ResponseResult.okResult(activity);
        } else {
            return ResponseResult.errorResult();
        }
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Activity activity = getById(id);
        activity.setxyf_activity_deleted("1");
        activity.setxyf_activity_deleted_time(new Date());
        boolean result = updateById(activity);
        if (result) {
            return ResponseResult.okResult(activity);
        } else {
            return ResponseResult.errorResult();
        }
    }

    @Override
    public ResponseResult getActivityById(Long id) {

        LambdaQueryWrapper<Activity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Activity::getxyf_activity_id, id);
        queryWrapper.eq(Activity::getxyf_activity_deleted, "0");
        Activity activity = activityMapper.selectOne(queryWrapper);

        if (activity != null) {
            return ResponseResult.okResult(activity);
        } else {
            return ResponseResult.errorResult();
        }
    }
}