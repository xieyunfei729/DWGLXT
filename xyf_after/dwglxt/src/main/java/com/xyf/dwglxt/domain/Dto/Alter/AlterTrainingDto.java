package com.xyf.dwglxt.domain.Dto.Alter;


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
public class AlterTrainingDto {
    //培训id（唯一）
    private Long xyf_training_id;
    //培训关联用户id
    private Long xyf_training_user_id;
    //培训名称
    private String xyf_trainingName;
    //培训类型
    private String xyf_training_type;
    //培训得分
    private int xyf_training_number;
    //培训开始时间
    private Date xyf_training_timestart;
    //培训结束
    private Date xyf_training_timeend;
    //培训备注
    private String xyf_training_note;
    //培训状态（1:缺席，0:正常，2:迟到，3:早退）
    private Long xyf_training_process;
    //培训关联文件id
    private Long xyf_training_files;
}