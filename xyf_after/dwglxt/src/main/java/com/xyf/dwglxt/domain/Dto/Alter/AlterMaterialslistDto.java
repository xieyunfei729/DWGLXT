package com.xyf.dwglxt.domain.Dto.Alter;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlterMaterialslistDto {

    // 入党材料列表id（唯一）
    private Long xyf_materialslist_id;

    // 入党材料列表名称
    private String xyf_materialslist_name;

    // 入党材料阶段
    private String xyf_materialslist_level;
}