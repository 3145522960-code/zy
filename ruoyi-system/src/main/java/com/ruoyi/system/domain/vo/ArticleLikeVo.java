package com.ruoyi.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.Date;
@Data
public class ArticleLikeVo {
    private static final long serialVersionUID = 1L;

    /** 点赞ID */
    private Integer id;

    /** 文章ID */
    @Excel(name = "文章ID")
    private Integer articleId;
    private String articleName;
    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;
    private String nickName;
    /** 是否点赞  1未点赞  2点赞*/
    private Integer isLike;


    /** 点赞日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "点赞日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date likeDate;
}
