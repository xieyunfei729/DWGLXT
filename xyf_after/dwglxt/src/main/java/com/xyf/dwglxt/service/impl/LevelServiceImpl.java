package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xyf.dwglxt.domain.Dto.Add.AddLevelDto;
import com.xyf.dwglxt.domain.Dto.Alter.AlterLevelDto;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Level;
import com.xyf.dwglxt.mapper.LevelMapper;
import com.xyf.dwglxt.service.LevelService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service("LevelService")
public class LevelServiceImpl extends ServiceImpl<LevelMapper, Level> implements LevelService {

    @Autowired
    LevelMapper levelMapper;

    @Override
    public ResponseResult add(AddLevelDto addLevelDto) {
        Level level = new Level();
        BeanUtils.copyProperties(addLevelDto, level);
        boolean res = save(level);
        if (res) {
            return ResponseResult.okResult(level);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult alter(AlterLevelDto alterLevelDto) {
        Level level = new Level();

        BeanUtils.copyProperties(alterLevelDto, level);
        if(updateById(level)){
            return ResponseResult.okResult(level);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult deleteById(Long id) {
        Level alevel = getById(id);
        alevel.setxyf_level_deleted("1");
        if(updateById(alevel)){
            return ResponseResult.okResult(alevel);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult getDataById(Long id) {
        Level level = getById(id);
        if (!level.getxyf_level_deleted().equals("1")) {
            return ResponseResult.okResult(level);
        }
        return ResponseResult.errorResult();
    }

    @Override
    public ResponseResult listLevels() {
        // 创建查询条件：只查询未删除的记录（deleted=0）
        LambdaQueryWrapper<Level> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Level::getxyf_level_deleted, "0");
        // 添加排序条件（按ID升序）
        queryWrapper.orderByAsc(Level::getxyf_level_id);
        // 执行查询
        List<Level> levelList = list(queryWrapper);
        // 返回查询结果
        return ResponseResult.okResult(levelList);
    }

}
