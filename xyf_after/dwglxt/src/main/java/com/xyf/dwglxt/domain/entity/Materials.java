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
@TableName("xyf_materials")
public class Materials {
    
    // 入党材料id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_materials_id")
    private Long xyf_materials_id;
    
    // 入党材料关联用户id
    @TableField("xyf_materials_user_id")
    private Long xyf_materials_user_id;
    
    // 入党材料名称
    @TableField("xyf_materials_name")
    private String xyf_materials_name;

    // 入党材料类型
    @TableField("xyf_materials_type")
    private String xyf_materials_type;
    
    // 入党材料备注
    @TableField("xyf_materials_note")
    private String xyf_materials_note;
    
    // 审核人id
    @TableField("xyf_materials_process_user_id")
    private Long xyf_materials_process_user_id;
    
    // 入党材料审核状态（1:失败，0:通过，2:审核中，3:未审核）
    @TableField("xyf_materials_process")
    private Long xyf_materials_process;
    
    // 入党材料处理失败信息
    @TableField("xyf_materials_process_msg")
    private String xyf_materials_process_msg;
    
    // 入党材料审核处理完毕时间
    @TableField("xyf_materials_process_time")
    private Date xyf_materials_process_time;
    
    // 入党材料上传时间
    @TableField("xyf_materials_create_time")
    private Date xyf_materials_create_time;
    
    // 入党材料最近更改时间
    @TableField("xyf_materials_alter_time")
    private Date xyf_materials_alter_time;
    
    // 入党材料删除状态（1:删除，0:存在）
    @TableField("xyf_materials_deleted")
    private String xyf_materials_deleted;
    
    // 入党材料删除时间
    @TableField("xyf_materials_deleted_time")
    private Date xyf_materials_deleted_time;
    
    // 入党材料关联文件id
    @TableField("xyf_materials_files")
    private String xyf_materials_files;
}