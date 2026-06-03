package com.xyf.dwglxt.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("xyf_upload")
public class Upload {
    //文件id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_upload_id")
    private Long xyf_upload_id;
    //文件地址
    @TableField("xyf_upload_location")
    private String xyf_upload_location;
    //文件名称
    @TableField("xyf_upload_name")
    private String xyf_upload_name;
    //文件旧名称
    @TableField("xyf_upload_oldName")
    private String xyf_upload_oldName;
    //文件上传时间
    @TableField("xyf_upload_create_time")
    private Date xyf_upload_create_time;
    //文件修改时间
    @TableField("xyf_upload_update_time")
    private Date xyf_upload_update_time;
}
