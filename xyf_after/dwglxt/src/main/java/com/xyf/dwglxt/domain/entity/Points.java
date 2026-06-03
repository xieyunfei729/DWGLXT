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
@TableName("xyf_points")
public class Points {
    //积分id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_points_id")
    private Long xyf_points_id;
    //积分关联用户id
    @TableField("xyf_points_user_id")
    private Long xyf_points_user_id;
    //积分类型
    @TableField("xyf_points_type")
    private String xyf_points_type;
    //积分得分
    @TableField("xyf_points_number")
    private int xyf_points_number;
    //积分备注
    @TableField("xyf_points_note")
    private String xyf_points_note;
    //积分状态（1:缺席，0:正常，2:迟到，3:早退）
    @TableField("xyf_points_process")
    private Long xyf_points_process;
    //积分审核处理信息
    @TableField("xyf_points_process_msg")
    private String xyf_points_process_msg;
    //审核人id
    @TableField("xyf_points_process_user_id")
    private Long xyf_points_process_user_id;
    //积分审核处理完毕时间
    @TableField("xyf_points_process_time")
    private Date xyf_points_process_time;
    //积分上传时间
    @TableField("xyf_points_create_time")
    private Date xyf_points_create_time;
    //积分最近更改时间
    @TableField("xyf_points_alter_time")
    private Date xyf_points_alter_time;
    //积分删除（1:删除，0:存在）
    @TableField("xyf_points_deleted")
    private String xyf_points_deleted;
    //积分删除时间
    @TableField("xyf_points_deleted_time")
    private Date xyf_points_deleted_time;
    //积分关联文件id
    @TableField("xyf_points_files")
    private Long xyf_points_files;
}