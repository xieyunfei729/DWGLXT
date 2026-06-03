package com.xyf.dwglxt.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.xyf.dwglxt.domain.entity.Level;
import com.xyf.dwglxt.enums.AppHttpCodeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @author FIMMLP@(￣︶￣ʃ❤ƪ)
 * Create by 2024/8/13 12:50
 * @version 1.0
 */

@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ResponseResult<T> implements Serializable {


    public static ResponseResult okResult(Object data) {
        ResponseResult result = new ResponseResult(200,"成功",  data);
        return result;
    }

    public static ResponseResult errorResult() {
        ResponseResult result = new ResponseResult(400,"失败", null);
        return result;
    }

    public static ResponseResult errorResult(int code, String msg) {
        ResponseResult result = new ResponseResult(code,msg, null);
        return result;
    }
    private Integer code;
    private String msg;
    private T data;
}
