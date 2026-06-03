package com.xyf.dwglxt.domain.Dto.Add;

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
public class AddAssessDto {
    // 考核名称
    private String xyf_assess_name;

    // 考核关联用户id
    private Long xyf_assess_user_id;

    // 考核类型
    private String xyf_assess_type;

    // 考核分数
    private Integer xyf_assess_number;

    // 考核备注
    private String xyf_assess_note;

    // 考核审核
    private Long xyf_assess_process;

    // 考核关联文件id
    private String xyf_assess_files;
}
