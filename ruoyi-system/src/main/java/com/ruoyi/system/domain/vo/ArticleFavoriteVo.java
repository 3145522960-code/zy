package com.ruoyi.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.Date;

@Data
public class ArticleFavoriteVo {
    private static final long serialVersionUID = 1L;

    /** 收藏ID */
    private Integer id;

    /** 文章ID */
    @Excel(name = "文章ID")
    private Integer articleId;
    private String articleName;
    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;
    private String nickName;
    /** 是否收藏 1未收藏  2收藏 */
    private Integer isFavorite;

    /** 收藏日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收藏日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date favoriteDate;
}
