package com.xyf.dwglxt.enums;

/**
 * @author FIMMLP@(￣︶￣ʃ❤ƪ)
 * Create by 2024/8/13 12:54
 * @version 1.0
 */

public enum SysEmailsEnum {

    PROCESS_FAIL("审核不通过！"),
    PROCESS_SUCCESS("审核通过！");


    SysEmailsEnum(String msg){
        this.msg = msg;
    }

    String msg;

    public String getMsg() {
        return msg;
    }
}
