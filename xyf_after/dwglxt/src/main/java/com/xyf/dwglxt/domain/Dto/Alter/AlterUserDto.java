package com.xyf.dwglxt.domain.Dto.Alter;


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
public class AlterUserDto {
    //用户id（唯一）
    private Long xyf_user_id;
    //用户名称
    private String xyf_user_username;
    //用户密码
    private String xyf_user_password;
    //用户真实姓名
    private String xyf_user_real_name;
    //用户性别
    private Character xyf_user_gender;
    //用户户籍
    private String xyf_user_native_place;
    //用户身份证
    private String xyf_user_number;
    //用户电话号码
    private String xyf_user_phone_number;;
    //用户入党介绍人1
    private String xyf_user_introducer1;
    //用户入党介绍人2
    private String xyf_user_introducer2;
    //用户邮箱
    private String xyf_user_email;
    //用户民族
    private String xyf_user_nation;
    //用户政治身份
    private String xyf_user_identity;
    //用户入党阶段
    private String xyf_user_level;
    //用用户权限（3:管理员，2:学生党员管理员，1:入党申请人，0:冻结，默认:1）
    private Long xyf_user_power;
    //用户班级
    private String xyf_user_class;
    //用户党校班级
    private String xyf_user_period;
    //用户递交入党申请书时间
    private Date xyf_user_alter_timeapply;
    //用户积极分子时间
    private Date xyf_user_alter_timeactivists;
    //用户发展对象时间
    private Date xyf_user_alter_timedevelopment;
    //用户正式党员时间
    private Date xyf_user_alter_timeparty;
    //用预备党员时间
    private Date xyf_user_alter_timepreparation;
    //用户个人简介
    private String xyf_user_introduce;
    //用户第一次登录
    private Character xyf_init;
}