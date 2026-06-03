package com.xyf.dwglxt.domain.Dto.Alter;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlterIntegralDto {
    // 积分id（唯一）
    private Long xyf_integral_id;

    // 积分名称
    private String xyf_integral_name;

    // 积分关联用户id
    private Long xyf_integral_user_id;

    // 积分类型
    private String xyf_integral_type;

    // 积分时间
    private Date xyf_integral_timestart;

    // 积分分数
    private Integer xyf_integral_number;

    // 积分备注
    private String xyf_integral_note;

    // 积分审核处理
    private String xyf_integral_process;

    // 积分关联文件id
    private String xyf_integral_files;
}
