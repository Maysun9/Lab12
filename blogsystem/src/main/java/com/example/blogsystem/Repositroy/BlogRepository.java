package com.example.blogsystem.Repositroy;

import com.example.blogsystem.Model.Blog;
import com.example.blogsystem.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Integer> {
    Blog findBlogById(Integer id);
    List<Blog> findBlogByUser(User user);
    Blog findBlogByTitle(String title);

    //extra endpoints
    List<Blog> findAllByOrderByTitleAsc();
    List<Blog> findBlogByTitleContainingOrBodyContaining(String title, String keyword);
    Integer countBlogByUser(User user);
}