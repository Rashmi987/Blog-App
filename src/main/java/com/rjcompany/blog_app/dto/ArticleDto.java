package com.rjcompany.blog_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.rjcompany.blog_app.entity.Status;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ArticleDto
{
    private Long id;
    private String title;
    private String shortDesc;
    private String content;
    private Boolean paid;
    private Double price;
    private Double rating;
    private Status status;
    private Integer readingMinutes;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long categoryId;

}
