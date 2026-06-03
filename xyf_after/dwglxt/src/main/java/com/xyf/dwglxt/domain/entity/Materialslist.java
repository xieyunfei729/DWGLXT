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
@TableName("xyf_materialslist")
public class Materialslist {

    // 入党材料列表id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_materialslist_id")
    private Long xyf_materialslist_id;

    // 入党材料列表名称
    @TableField("xyf_materialslist_name")
    private String xyf_materialslist_name;

    // 入党材料阶段
    @TableField("xyf_materialslist_level")
    private String xyf_materialslist_level;

    // 入党材料列表删除状态（1:删除，0:存在）
    @TableField("xyf_materialslist_deleted")
    private String xyf_materialslist_deleted;
}