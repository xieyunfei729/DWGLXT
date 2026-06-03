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
@TableName("xyf_user")
public class User {
    //用户id（唯一）
    @TableId(type = IdType.AUTO, value = "xyf_user_id")
    private Long xyf_user_id;
    //用户名称
    @TableField("xyf_user_username")
    private String xyf_user_username;
    //用户密码
    @TableField("xyf_user_password")
    private String xyf_user_password;
    //用户真实姓名
    @TableField("xyf_user_real_name")
    private String xyf_user_real_name;
    //用户性别
    @TableField("xyf_user_gender")
    private Character xyf_user_gender;
    //用户户籍
    @TableField("xyf_user_native_place")
    private String xyf_user_native_place;
    //用户身份证
    @TableField("xyf_user_number")
    private String xyf_user_number;
    //用户电话号码
    @TableField("xyf_user_phone_number")
    private String xyf_user_phone_number;;
    //用户入党介绍人1
    @TableField("xyf_user_introducer1")
    private String xyf_user_introducer1;
    //用户入党介绍人2
    @TableField("xyf_user_introducer2")
    private String xyf_user_introducer2;
    //用户邮箱
    @TableField("xyf_user_email")
    private String xyf_user_email;
    //用户民族
    @TableField("xyf_user_nation")
    private String xyf_user_nation;
    //用户政治身份
    @TableField("xyf_user_identity")
    private String xyf_user_identity;
    //用户入党阶段
    @TableField("xyf_user_level")
    private String xyf_user_level;
    //用用户权限（3:管理员，2:学生党员管理员，1:入党申请人，0:冻结，默认:1）
    @TableField("xyf_user_power")
    private Long xyf_user_power;
    //用户班级
    @TableField("xyf_user_class")
    private String xyf_user_class;
    //用户党校班级
    @TableField("xyf_user_period")
    private String xyf_user_period;
    //用户创建时间
    @TableField("xyf_user_create_time")
    private Date xyf_user_create_time;
    //用户递交入党申请书时间
    @TableField("xyf_user_alter_timeapply")
    private Date xyf_user_alter_timeapply;
    //用户积极分子时间
    @TableField("xyf_user_alter_timeactivists")
    private Date xyf_user_alter_timeactivists;
    //用户发展对象时间
    @TableField("xyf_user_alter_timedevelopment")
    private Date xyf_user_alter_timedevelopment;
    //用户正式党员时间
    @TableField("xyf_user_alter_timeparty")
    private Date xyf_user_alter_timeparty;
    //用预备党员时间
    @TableField("xyf_user_alter_timepreparation")
    private Date xyf_user_alter_timepreparation;
    //用户最近更改时间
    @TableField("xyf_user_alter_time")
    private Date xyf_user_alter_time;
    //用户最近活跃时间
    @TableField("xyf_user_activity_time")
    private Date xyf_user_activity_time;
    //用户删除（1:删除，0:存在）
    @TableField("xyf_user_deleted")
    private String xyf_user_deleted;
    //用户删除时间
    @TableField("xyf_user_deleted_time")
    private Date xyf_user_deleted_time;
    //用户关联文件
    @TableField("xyf_user_file_path")
    private String xyf_user_file_path;
    //用户关联文件路径
    @TableField("xyf_user_file_cache_path")
    private String xyf_user_file_cache_path;
    //用户个人简介
    @TableField("xyf_user_introduce")
    private String xyf_user_introduce;
    //用户第一次登录
    @TableField("xyf_user_init")
    private Character xyf_init;
}