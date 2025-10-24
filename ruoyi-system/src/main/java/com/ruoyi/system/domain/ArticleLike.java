package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文章点赞对象 Article_Like
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Data
public class ArticleLike extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 点赞ID */
    private Integer id;

    /** 文章ID */
    @Excel(name = "文章ID")
    private Integer articleId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 是否点赞  1未点赞  2点赞*/
    private Integer isLike;


    /** 点赞日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "点赞日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date likeDate;


}
