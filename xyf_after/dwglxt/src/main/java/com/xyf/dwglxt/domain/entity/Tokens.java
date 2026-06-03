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
@TableName("xyf_tokens")
public class Tokens {
    
    // token,id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_tokens_id")
    private Long xyf_tokens_id;
    
    // token秘钥（唯一）
    @TableField("xyf_tokens_tokenkey")
    private String xyf_tokens_tokenkey;

    // token关联用户id
    @TableField("xyf_tokens_user_id")
    private Long xyf_tokens_user_id;
    
    // token创建时间
    @TableField("xyf_tokens_create_time")
    private Date xyf_tokens_create_time;

    // token删除（1:删除，0:存在）
    @TableField("xyf_tokens_deleted")
    private String xyf_tokens_deleted;
    
    // token删除时间
    @TableField("xyf_tokens_deleted_time")
    private Date xyf_tokens_deleted_time;
}