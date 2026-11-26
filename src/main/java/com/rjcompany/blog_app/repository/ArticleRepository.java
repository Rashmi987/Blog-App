package com.rjcompany.blog_app.repository;

import com.rjcompany.blog_app.entity.Article;
import com.rjcompany.blog_app.entity.Category;
import com.rjcompany.blog_app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    //custom method
    List<Article> findByCategory(Category category);
    List<Article> findByUser(User user);
    List<Article> findByCategoryAndUser(Category category, User user);
}
