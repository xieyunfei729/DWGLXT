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
public class AlterClassDto {
    // 班级id（唯一）
     private Long xyf_class_id;


    // 班级名称（唯一）
     private String xyf_class_name;
}
