package com.ruoyi.system.domain.vo;

import lombok.Data;
import org.springframework.web.bind.annotation.RequestParam;

@Data
public class FavoriteOrLikeVo {

    private Long authorId;
    private Long id;
    private  Long categoryId;
    private Long isFlag;
}
