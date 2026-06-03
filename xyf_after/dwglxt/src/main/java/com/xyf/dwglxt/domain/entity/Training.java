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
@TableName("xyf_training")
public class Training {
    //培训id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_training_id")
    private Long xyf_training_id;
    //培训关联用户id
    @TableField("xyf_training_user_id")
    private Long xyf_training_user_id;
    //培训名称
    @TableField("xyf_training_name")
    private String xyf_trainingName;
    //培训类型
    @TableField("xyf_training_type")
    private String xyf_training_type;
    //培训得分
    @TableField("xyf_training_number")
    private int xyf_training_number;
    //培训开始时间
    @TableField("xyf_training_timestart")
    private Date xyf_training_timestart;
    //培训结束
    @TableField("xyf_training_timeend")
    private Date xyf_training_timeend;
    //培训备注
    @TableField("xyf_training_note")
    private String xyf_training_note;
    //培训状态（1:缺席，0:正常，2:迟到，3:早退）
    @TableField("xyf_training_process")
    private Long xyf_training_process;
    //培训审核处理信息
    @TableField("xyf_training_process_msg")
    private String xyf_training_process_msg;
    //审核人id
    @TableField("xyf_training_process_user_id")
    private Long xyf_training_process_user_id;
    //培训审核处理完毕时间
    @TableField("xyf_training_process_time")
    private Date xyf_training_process_time;
    //培训上传时间
    @TableField("xyf_training_create_time")
    private Date xyf_training_create_time;
    //培训最近更改时间
    @TableField("xyf_training_alter_time")
    private Date xyf_training_alter_time;
    //培训删除（1:删除，0:存在）
    @TableField("xyf_training_deleted")
    private String xyf_training_deleted;
    //培训删除时间
    @TableField("xyf_training_deleted_time")
    private Date xyf_training_deleted_time;
    //培训关联文件id
    @TableField("xyf_training_files")
    private Long xyf_training_files;
}