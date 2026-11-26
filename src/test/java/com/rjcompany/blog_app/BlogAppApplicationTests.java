package com.rjcompany.blog_app;

import com.rjcompany.blog_app.service.CategoryService;
import com.rjcompany.blog_app.utils.ArticleModelMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BlogAppApplicationTests {

	@Autowired
	private CategoryService categoryService;

	@Autowired
	private ArticleModelMapper articleModelMapper;

	@Test
	public void TestBean() {
		System.out.println("testing bean");
		categoryService.create();
		System.out.println(articleModelMapper);
	}

}
