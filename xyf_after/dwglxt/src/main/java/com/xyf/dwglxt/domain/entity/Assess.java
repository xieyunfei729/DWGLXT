package com.xyf.dwglxt.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("xyf_assess")
public class Assess {

    // 考核id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_assess_id")
    private Long xyf_assess_id;

    // 考核关联用户id
    @TableField("xyf_assess_user_id")
    private Long xyf_assess_user_id;

    // 考核名称
    @TableField("xyf_assess_name")
    private String xyf_assess_name;

    // 考核类型
    @TableField("xyf_assess_type")
    private String xyf_assess_type;

    // 考核分数
    @TableField("xyf_assess_number")
    private Integer xyf_assess_number;

    // 考核备注
    @TableField("xyf_assess_note")
    private String xyf_assess_note;

    // 考核审核（1:失败，0:通过，2:审核中，3:未审核）
    @TableField("xyf_assess_process")
    private Long xyf_assess_process;

    // 考核审核处理信息
    @TableField("xyf_assess_process_msg")
    private String xyf_assess_process_msg;

    // 审核人id
    @TableField("xyf_assess_process_user_id")
    private Long xyf_assess_process_user_id;

    // 考核审核处理完毕时间
    @TableField("xyf_assess_process_time")
    private Date xyf_assess_process_time;

    // 考核上传时间
    @TableField("xyf_assess_create_time")
    private Date xyf_assess_create_time;

    // 考核最近更改时间（虚拟列）
    @TableField("xyf_assess_alter_time")
    private Date xyf_assess_alter_time;

    // 考核删除（1:删除，0:存在）
    @TableField("xyf_assess_deleted")
    private String xyf_assess_deleted;

    // 考核删除时间
    @TableField("xyf_assess_deleted_time")
    private Date xyf_assess_deleted_time;

    // 考核关联文件id
    @TableField("xyf_assess_files")
    private String xyf_assess_files;
}
