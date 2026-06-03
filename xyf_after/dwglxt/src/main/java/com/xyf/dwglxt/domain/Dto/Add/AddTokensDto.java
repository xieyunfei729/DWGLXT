package com.xyf.dwglxt.domain.Dto.Add;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddTokensDto {

    // token关联用户id
    private Long xyf_tokens_user_id;


}
