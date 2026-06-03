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
@TableName("xyf_class")
public class Class {
    
    // 班级id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_class_id")
    private Long xyf_class_id;
    
    // 班级名称（唯一）
    @TableField("xyf_class_name")
    private String xyf_class_name;
    
    // 班级创建时间
    @TableField("xyf_class_create_time")
    private Date xyf_class_create_time;
    
    // 班级名称最近修改时间
    @TableField("xyf_class_alter_time")
    private Date xyf_class_alter_time;
    
    // 班级删除（1:删除，0:存在）
    @TableField("xyf_class_deleted")
    private String xyf_class_deleted;
    
    // 班级删除时间
    @TableField("xyf_class_deleted_time")
    private Date xyf_class_deleted_time;
}