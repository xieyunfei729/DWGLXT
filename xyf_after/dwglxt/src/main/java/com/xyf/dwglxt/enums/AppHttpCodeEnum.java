package com.xyf.dwglxt.enums;

/**
 * @author FIMMLP@(￣︶￣ʃ❤ƪ)
 * Create by 2024/8/13 12:54
 * @version 1.0
 */

public enum AppHttpCodeEnum {

    SUCCESS(200,"成功！"),
    LOGIN_SUCCESS(200, "登录成功！"),
    TOKEN_SUCCESS(200, "Token有效！"),
    REGISTER_SUCCESS(200, "注册成功！"),
    FORGOT_USER_PASSWORD_INIT(200, "指定用户密码已初始化！"),
    BATCH_REGISTER_SUCCESS(200, "批量注册成功！"),
    EDUCATION_SUCCESS(200, "教育经历，上传成功！"),
    FILE_UPLOAD_IN_PROGRESS(210, "文件，正在上传!"),
    FILE_UPLOAD_SUCCESS(200, "文件，上传成功！"),
    HONOR_SUCCESS(200, "荣誉资料，上传成功！"),
    PAPER_SUCCESS(200, "论文资料，上传成功！"),
    PROJECT_SUCCESS(200, "项目资料，上传成功！"),
    SOFTWARE_SUCCESS(200, "软件著作资料，上传成功！"),
    TOPIC_SUCCESS(200, "课题，上传成功！"),
    WORK_SUCCESS(200, "工作经历，上传成功！"),
    FIND_SUCCESS(200, "查询成功！"),
    ALTER_SUCCESS(200, "修改成功！"),
    DEPARTMENT_SUCCESS(200, "新填部门成功！"),
    AUDIT_SUCCESS(200, "审核成功！"),
    SUBMIT_FOR_REVIEW_SUCCESS(200, "提交审核成功！"),
    DELETE_SUCCESS(200, "删除成功！"),
    RETRIAL_SUCCESS(200, "已申请再审！"),
    SHORTLIST_SUCCESS(200, "已向用户申请！"),
    OUT_SUCCESS(200, "账号已登出！"),
    TOKEN_ADD_SUCCESS(200, "记录Token成功！"),
    ALTER_PASSWORD_SUCCESS(200, "密码修改成功！"),
    RULES_SUCCESS(200, "添加规则成功！"),



    NO_LOGIN(401, "请先登录！"),
    NO_PERMISSION(402,"无权限操作！"),
    PASSWORD_ERROR(403, "密码错误，请重试！"),
    TOKEN_INVALID(400, "Token丢失！"),
    TOKEN_OVERDUE(401, "登录过期，请重新登录！"),


    NO_FIND(500, "资源未找到！"),
    POWER_ERROR(500, "权限不足，无法操作！"),
    SYSTEN_ERROR(500, "系统错误，请联系网站管理人员！"),
    USERNAME_ERROR(500,"用户名或密码，错误！"),
    USERNAME_YF_ERROR(500, "用户名，已被注册！"),
    EMAIL_ERROR(500,"邮箱地址或密码，错误！"),
    PHONENUMBER_ERROR(500,"电话号码或密码，错误！"),
    FILE_UPLOAD_ERROR(500,"文件上传失败，请联系网站管理人员！" ),
    PAGENUM_NOT_NULL(500, "查询页码，不能为空！"),
    PAGESIZE_NOT_NULL(500, "查询页面显示行数，不能为空！"),
    START_TIME_AFTER_END_TIME(500, "起始时间大于终止时间！"),
    NO_NULL(500, "修改数据不能为空！"),
    ALTER_ERROR(500, "修改失败！"),
    ALTER_ID_NOT_NULL(500, "修改列id不能为空！"),
    DELETE_ERROR(500, "删除失败！"),
    ACCOUNT_FREEZE(500, "账户已被冻结，无法进行操作！"),
    OUT_ERROR(500, "账号登出失败！"),
    USER_ALTER_ERROR(500, "当前用户无法更改！"),



    USER_USERNAME_NOT_NULL(510, "用户名，不能为空！"),
    USER_PASSWORD_NOT_NULL(510, "密码，不能为空！"),
    USER_PHONENUMBER_NOT_NULL(510, "电话号码，不能为空！"),
    USER_EMAIL_NOT_NULL(510, "邮箱地址，不能为空！"),
    USER_NAME_NOT_NULL(510, "真实姓名，不能为空！"),
    USER_USERNAME_EXIST(510, "用户名，已被注册！"),
    USER_PHONENUMBER_EXIST(510, "电话号码，已被注册！"),
    USER_EMAIL_EXIST(510, "邮箱，已被注册！"),
    USER_EMAIL_NO_EXIST(510, "邮箱，未被注册！"),
    USER_FORGOT_EMAIL_NO_60(510, "请不要重复发送密码重置验证码！"),
    USER_USERNAME_ERROR(510, "格式错误，用户名只包含：语言、数字、下划线（_）或连字符（-）！"),
    USER_EMAIL_ERROR(510, "邮箱格式错误，请检查！"),
    USER_PHONENUMBER_ERROR(510, "电话号码格式错误，请检查！"),
    EDUCATION_SCHOOL_NOT_NULL(510, "毕业学校，不能为空！"),
    EDUCATION_MAJOR_NOT_NULL(510, "所学专业，不能为空！"),
    EDUCATION_ADMISSION_TIME_NOT_NULL(510, "入学时间，不能为空！"),
    EDUCATION_GRADUATION_TIME_NOT_NULL(510, "毕业时间，不能为空！"),
    FILE_NOT_NULL(510, "上传文件，不能为空！"),
    HONOR_NAME_NOT_NULL(510, "荣誉名称，不能为空！"),
    HONOR_TYPE_NOT_NULL(510, "荣誉类型，不能为空！"),
    HONOR_LEVEL_NOT_NULL(510, "荣誉类型，不能为空！"),
    HONOR_OBTAINING_TIME_NOT_NULL(510, "荣誉获得时间，不能为空！"),
    PAPER_NAME_NOT_NULL(510, "论文名称，不能为空！"),
    PAPER_TYPE_NOT_NULL(510, "论文类型，不能为空！"),
    PAPER_JOURNAL_NOT_NULL(510, "学士期刊，不能为空！"),
    PAPER_PUBLICATION_DATE_NOT_NULL(510, "出版日期，不能为空！"),
    PROJECT_NAME_NOT_NULL(510, "项目名称，不能为空！"),
    PROJECT_TYPE_NOT_NULL(510, "项目类型，不能为空！"),
    PROJECT_TIME_NOT_NULL(510, "项目完成时间，不能为空！"),
    PROJECT_NUMBER_NOT_NULL(510, "项目团队人数，不能为空！"),
    SOFTWARE_NAME_NOT_NULL(510, "软件著作名称，不能为空！"),
    SOFTWARE_STAGE_NOT_NULL(510, "软件著作阶段，不能为空！"),
    SOFTWARE_STATE_NOT_NULL(510, "软件著作状态，不能为空！"),
    SOFTWARE_TIME_NOT_NULL(510, "软件著作完成日期，不能为空！"),
    SOFTWARE_NUMBER_NOT_NULL(510, "软件著作团队人数，不能为空！"),
    TOPIC_NAME_NOT_NULL(510, "课题名称，不能为空！"),
    TOPIC_TYPE_NOT_NULL(510, "课题类型，不能为空！"),
    TOPIC_NUMBER_NOT_NULL(510, "课题团队人数，不能为空！"),
    TOPIC_START_TIME_NOT_NULL(510, "课题开始时间，不能为空！"),
    TOPIC_END_TIME_NOT_NULL(510, "课题结束时间，不能为空！"),
    WORK_NAME_NOT_NULL(510, "单位名称，不能为空！"),
    WORK_DUTIES_NOT_NULL(510, "工作担任职务，不能为空！"),
    WORK_START_TIME_NOT_NULL(510, "任职开始时间，不能为空！"),
    WORK_END_TIME_NOT_NULL(510, "任职结束时间，不能为空！"),
    ALTER_POWER_ERROR(510, "用户权限低于修改权限！"),
    ALTER_USER_POWER_ERROR(510, "你没有权限更改此用户！"),
    ALTER_MSG_ERROR(510, "更改信息错误，请检查！"),
    DEPARTMENT_NAME_NOT_NULL(510, "部门名，不能为空！"),
    DEPARTMENT_NAME_EXIST(510, "部门已被注册！"),
    PROCESS_NAME_NOT_NULL(510, "审核名，不能为空！"),
    PROCESS_NAME_EXIST(510, "审核名已被注册！"),
    UNABLE_TO_REVIEW_ONESELF(510, "无法审核自己！"),
    UNDER_REVIEW(510, "正在审核中，请勿重复审核！"),
    DOWNLOAD_NO_POWER(510, "没有下载权限！"),
    RETRIAL_ERROR(510, "申请再审失败！"),
    SHORTLIST_FIND(510, "已申请，请勿重复操作！"),
    SHORTLIST_NO_OWN(510, "无法向自己申请！"),
    APPLY_FUNCTION_NOT_NULL(510, "功能列表指定错误！"),
    APPLY_FUNCTION_NOT_FIND(510, "功能列表对应例不存在！"),
    NEW_PASSWORD_NOT_NULL(510, "新密码，不能为空！"),
    BATCH_REGISTER_ERROR(510, "部分列数据有误，错误列无法进行注册！"),
    LAST_TIME_AFTER_PUBLICATION_DATE(510, "最后修改时间不能大于出版日期！"),
    EDUCATION_ADMISSION_TIME_AFTER_GRADUATION_TIME(510, "入学时间不能大于毕业时间！"),
    RULES_NAME_NOT_NULL(510, "规则名称不能为空！"),
    RULES_STR_NOT_NULL(510, "规则不能为空！"),
    RULES_NAME_EXIST(510, "规则名称已被注册！"),
    RULES_STR_ERROR(510, "规则有误请检查规则！"),
    RULES_NO_FIND(510, "规则未找到！");


    AppHttpCodeEnum(int code, String msg){
        this.code = code;
        this.msg = msg;
    }

    int code;
    String msg;

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
