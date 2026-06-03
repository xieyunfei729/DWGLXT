package com.xyf.dwglxt.domain.Dto.Add;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddMaterialslistDto {
    // 入党材料列表名称
    private String xyf_materialslist_name;

    // 入党材料阶段
    private String xyf_materialslist_level;
}