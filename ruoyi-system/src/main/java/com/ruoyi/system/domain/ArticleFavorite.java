package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文章收藏对象 Article_Favorite
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Data
public class ArticleFavorite extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 收藏ID */
    private Integer id;

    /** 文章ID */
    @Excel(name = "文章ID")
    private Integer articleId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 是否收藏 1未收藏  2收藏 */
    private Integer isFavorite;

    /** 收藏日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收藏日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date favoriteDate;


}
