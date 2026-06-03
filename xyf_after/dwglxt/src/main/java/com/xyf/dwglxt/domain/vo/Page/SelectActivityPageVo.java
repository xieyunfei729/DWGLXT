package com.xyf.dwglxt.domain.vo.Page;

import com.xyf.dwglxt.domain.Dto.Select.SelectActivityDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SelectActivityPageVo {

    private SelectActivityDto apply;
    //页码
    private Integer pageNum;
    //页面显示行数
    private Integer pageSize;

}