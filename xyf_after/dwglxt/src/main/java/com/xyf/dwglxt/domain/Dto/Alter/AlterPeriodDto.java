package com.xyf.dwglxt.domain.Dto.Alter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlterPeriodDto {
    // 入党班级id（唯一）
     private Long xyf_period_id;


    // 入党班级名称（唯一）
     private String xyf_period_name;
}
