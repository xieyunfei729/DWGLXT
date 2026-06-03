package com.xyf.dwglxt.utils;

import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author FIMMLP@(￣︶￣ʃ❤ƪ)
 * Create by 2024/8/18 20:26
 * @version 1.0
 */

public class BeanCopyUtils {

    public static <V>V copyBean(Object source,Class<V> clazz){

        V result = null;

        try {
            result = clazz.newInstance();
            BeanUtils.copyProperties(source, result);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public static <O,V> List<V> copyBeanList(List<O> list, Class<V> clazz){
        return list.stream()
                .map(o -> copyBean(o, clazz))
                .collect(Collectors.toList());
    }

}
