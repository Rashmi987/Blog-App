package com.rjcompany.blog_app.controller;


import com.rjcompany.blog_app.dto.ArticleDto;
import com.rjcompany.blog_app.entity.User;
import com.rjcompany.blog_app.service.ArticleService;
import com.rjcompany.blog_app.service.impl.ArticleServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/articles")
@RequiredArgsConstructor
public class ArticleController
{
    private final ArticleService articleService;

    //@RequestMapping("/create")
    @PostMapping
    public ResponseEntity<ArticleDto> createArticle(@RequestBody ArticleDto articleDto)
    {
        ArticleDto articleDto1 = articleService.createArticle(articleDto);
        return new ResponseEntity<>(articleDto1, HttpStatus.CREATED);
    }

    @PutMapping("/{articleId}")
    public ArticleDto update(@PathVariable Long articleId, @RequestBody ArticleDto articleDto)
    {
        return articleService.updateArticle(articleDto,articleId);
    }

    @GetMapping
    public Page<ArticleDto> getArticle(Pageable pageable)
    {
        return articleService.getAll(pageable);
    }

    @GetMapping("/{articleId}")
    public ArticleDto getSingle(@PathVariable Long articleId)
    {
        return articleService.getArticle(articleId);
    }


    //create API to get articles of specific category
    @GetMapping("/category/{categoryId}")
    public List<ArticleDto> getArticleByCategory(@PathVariable("categoryId") Long categoryId)
    {
        return articleService.getArticleOfCategory(categoryId);
    }

    @GetMapping("/user/{userId}")
    public List<ArticleDto> getArticlesByUser(@PathVariable("userId")Integer userId)
    {
        return articleService.getCategoryOfUser(userId);
    }
}
