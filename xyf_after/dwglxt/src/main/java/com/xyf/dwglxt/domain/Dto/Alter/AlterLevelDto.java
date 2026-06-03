package com.xyf.dwglxt.domain.Dto.Alter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlterLevelDto {
    // 入党阶段班级id（唯一）
    private Long xyf_level_id;

    // 入党阶段班级名称（唯一）
    private String xyf_level_name;

}
