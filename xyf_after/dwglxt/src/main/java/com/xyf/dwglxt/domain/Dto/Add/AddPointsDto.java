package com.xyf.dwglxt.domain.Dto.Add;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("xyf_points")
public class AddPointsDto {
    //积分关联用户id
    private Long xyf_points_user_id;
    //积分类型
    private String xyf_points_type;
    //积分得分
    private int xyf_points_number;
    //积分备注
    private String xyf_points_note;
    //积分状态（1:缺席，0:正常，2:迟到，3:早退）
    private Long xyf_points_process;
    //积分关联文件id
    private Long xyf_points_files;
}