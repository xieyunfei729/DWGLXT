package com.xyf.dwglxt.domain.Dto.Select;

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
public class SelectMaterialsDto {
    // 入党材料名称
    private String xyf_materials_name;

    // 入党材料关联用户id
    private Long xyf_materials_user_id;

    // 入党材料类型
    private String xyf_materials_type;

    // 入党材料审核
    private String xyf_materials_process;
}
