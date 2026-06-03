package com.xyf.dwglxt.domain.Dto.Add;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddActivityDto {
    //活动名称
    private String xyf_activityName;
    //活动关联用户id
    private Long xyf_activity_user_id;
    //活动类型
    private String xyf_activity_type;
    //活动时间
    private Date xyf_activity_time;
    //活动时长
    private int xyf_activity_number;
    //活动备注
    private String xyf_activity_note;
    //活动状态（1:待审核，0:待提交，2:成功，3:失败）
    private long xyf_activity_process;
    //活动关联文件id
    private long xyf_activity_files;
}
