package com.example.blog.service.impl;

import com.example.blog.dto.BlogDTO;
import com.example.blog.entity.Blog;
import com.example.blog.repository.BlogRepository;
import com.example.blog.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogServiceImpl implements BlogService {

    private final BlogRepository blogRepository;

    @Autowired
    public BlogServiceImpl(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    @Override
    public List<Blog> getAllBlogs() {
        return blogRepository.findAllByOrderByCreatedAtDesc();
    }

    @Override
    public Blog getBlogById(Long id) {
        Optional<Blog> blog = blogRepository.findById(id);
        if (blog.isPresent()) {
            Blog foundBlog = blog.get();
            foundBlog.setViewCount(foundBlog.getViewCount() + 1);
            return blogRepository.save(foundBlog);
        }
        throw new RuntimeException("Blog not found with id: " + id);
    }

    @Override
    public Blog createBlog(BlogDTO blogDTO) {
        Blog blog = new Blog();
        blog.setTitle(blogDTO.getTitle());
        blog.setContent(blogDTO.getContent());
        blog.setAuthor(blogDTO.getAuthor());
        blog.setCategory(blogDTO.getCategory());
        return blogRepository.save(blog);
    }

    @Override
    public Blog updateBlog(Long id, BlogDTO blogDTO) {
        Optional<Blog> existingBlog = blogRepository.findById(id);
        if (existingBlog.isPresent()) {
            Blog blog = existingBlog.get();
            blog.setTitle(blogDTO.getTitle());
            blog.setContent(blogDTO.getContent());
            blog.setAuthor(blogDTO.getAuthor());
            blog.setCategory(blogDTO.getCategory());
            return blogRepository.save(blog);
        }
        throw new RuntimeException("Blog not found with id: " + id);
    }

    @Override
    public void deleteBlog(Long id) {
        if (!blogRepository.existsById(id)) {
            throw new RuntimeException("Blog not found with id: " + id);
        }
        blogRepository.deleteById(id);
    }

    @Override
    public List<Blog> getBlogsByCategory(String category) {
        return blogRepository.findByCategory(category);
    }

    @Override
    public List<Blog> getBlogsByAuthor(String author) {
        return blogRepository.findByAuthor(author);
    }

    @Override
    public List<Blog> searchBlogsByTitle(String title) {
        return blogRepository.findByTitleContaining(title);
    }
}