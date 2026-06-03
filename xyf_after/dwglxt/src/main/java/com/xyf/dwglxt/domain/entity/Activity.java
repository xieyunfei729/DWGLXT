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
@TableName("xyf_activity")
public class Activity {
    //活动id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_activity_id")
    private Long xyf_activity_id;
    //活动关联用户id
    @TableField("xyf_activity_user_id")
    private Long xyf_activity_user_id;
    //活动名称
    @TableField("xyf_activity_name")
    private String xyf_activityName;
    //活动类型
    @TableField("xyf_activity_type")
    private String xyf_activity_type;
    //活动时间
    @TableField("xyf_activity_time")
    private Date xyf_activity_time;
    //活动时长
    @TableField("xyf_activity_number")
    private int xyf_activity_number;
    //活动备注
    @TableField("xyf_activity_note")
    private String xyf_activity_note;
    //活动状态（1:缺席，0:正常，2:迟到，3:早退）
    @TableField("xyf_activity_process")
    private Long xyf_activity_process;
    //活动审核处理信息
    @TableField("xyf_activity_process_msg")
    private String xyf_activity_process_msg;
    //审核人id
    @TableField("xyf_activity_process_user_id")
    private Long xyf_activity_process_user_id;
    //活动审核处理完毕时间
    @TableField("xyf_activity_process_time")
    private Date xyf_activity_process_time;
    //活动上传时间
    @TableField("xyf_activity_create_time")
    private Date xyf_activity_create_time;
    //活动最近更改时间
    @TableField("xyf_activity_alter_time")
    private Date xyf_activity_alter_time;
    //活动删除（1:删除，0:存在）
    @TableField("xyf_activity_deleted")
    private String xyf_activity_deleted;
    //活动删除时间
    @TableField("xyf_activity_deleted_time")
    private Date xyf_activity_deleted_time;
    //活动关联文件id
    @TableField("xyf_activity_files")
    private Long xyf_activity_files;
}
