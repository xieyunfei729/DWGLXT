package com.xyf.dwglxt.domain.Dto.Add;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddMaterialsDto {
    // 入党材料名称
    private String xyf_materials_name;

    // 入党材料关联用户id
    private Long xyf_materials_user_id;

    // 入党材料类型
    private String xyf_materials_type;

    // 入党材料备注
    private String xyf_materials_note;

    // 入党材料审核状态（1:待审核，0:待提交，2:成功，3:失败）
    private Long xyf_materials_process;

    // 入党材料关联文件id
    private String xyf_materials_files;
}
