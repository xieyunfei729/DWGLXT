package com.xyf.dwglxt.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("xyf_level")
public class Level {
    
    // 入党阶段班级id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_level_id")
    private Long xyf_level_id;
    
    // 入党阶段班级名称（唯一）
    @TableField("xyf_level_name")
    private String xyf_level_name;
    
    // 入党阶段班级删除（1:删除，0:存在）
    @TableField("xyf_level_deleted")
    private String xyf_level_deleted;
}