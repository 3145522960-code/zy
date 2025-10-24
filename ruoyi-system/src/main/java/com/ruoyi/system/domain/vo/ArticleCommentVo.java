package com.ruoyi.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.Date;
@Data
public class ArticleCommentVo {
    private static final long serialVersionUID = 1L;

    private String nickName;
    private String imageUrl;


    /** 评论ID */
    private Integer id;

    /** 文章ID */
    @Excel(name = "文章ID")
    private Integer articleId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 评论内容 */
    @Excel(name = "评论内容")
    private String content;

    /** 评论日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "评论日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date commentDate;

    /** 父评论ID（回复功能） */
    @Excel(name = "父评论ID", readConverterExp = "回=复功能")
    private Integer parentId;
}
