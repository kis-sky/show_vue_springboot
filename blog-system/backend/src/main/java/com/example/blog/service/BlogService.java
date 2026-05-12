package com.example.blog.service;

import com.example.blog.dto.BlogDTO;
import com.example.blog.entity.Blog;

import java.util.List;

public interface BlogService {
    List<Blog> getAllBlogs();
    Blog getBlogById(Long id);
    Blog createBlog(BlogDTO blogDTO);
    Blog updateBlog(Long id, BlogDTO blogDTO);
    void deleteBlog(Long id);
    List<Blog> getBlogsByCategory(String category);
    List<Blog> getBlogsByAuthor(String author);
    List<Blog> searchBlogsByTitle(String title);
}