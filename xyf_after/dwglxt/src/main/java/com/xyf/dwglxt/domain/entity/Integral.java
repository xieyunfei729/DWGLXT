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
@TableName("xyf_integral")
public class Integral {
    
    // 积分id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_integral_id")
    private Long xyf_integral_id;
    
    // 积分关联用户id
    @TableField("xyf_integral_user_id")
    private Long xyf_integral_user_id;
    
    // 积分名称
    @TableField("xyf_integral_name")
    private String xyf_integral_name;
    
    // 积分类型
    @TableField("xyf_integral_type")
    private String xyf_integral_type;
    
    // 积分时间
    @TableField("xyf_integral_timestart")
    private Date xyf_integral_timestart;
    
    // 积分分数
    @TableField("xyf_integral_number")
    private Integer xyf_integral_number;
    
    // 积分备注
    @TableField("xyf_integral_note")
    private String xyf_integral_note;
    
    // 积分审核状态（1:失败，0:通过，2:审核中，3:未审核）
    @TableField("xyf_integral_process")
    private Long xyf_integral_process;
    
    // 积分审核处理信息
    @TableField("xyf_integral_process_msg")
    private String xyf_integral_process_msg;
    
    // 审核人id
    @TableField("xyf_integral_process_user_id")
    private Long xyf_integral_process_user_id;
    
    // 积分审核处理完毕时间
    @TableField("xyf_integral_process_time")
    private Date xyf_integral_process_time;
    
    // 积分上传时间
    @TableField("xyf_integral_create_time")
    private Date xyf_integral_create_time;
    
    // 积分最近更改时间
    @TableField("xyf_integral_alter_time")
    private Date xyf_integral_alter_time;
    
    // 积分删除状态（1:删除，0:存在）
    @TableField("xyf_integral_deleted")
    private String xyf_integral_deleted;
    
    // 积分删除时间
    @TableField("xyf_integral_deleted_time")
    private Date xyf_integral_deleted_time;
    
    // 积分关联文件id
    @TableField("xyf_integral_files")
    private String xyf_integral_files;
}