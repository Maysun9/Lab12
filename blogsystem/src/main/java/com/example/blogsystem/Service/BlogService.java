package com.example.blogsystem.Service;

import com.example.blogsystem.Api.ApiException;
import com.example.blogsystem.DTO.BlogDTO;
import com.example.blogsystem.Model.Blog;
import com.example.blogsystem.Model.User;
import com.example.blogsystem.Repositroy.AuthRepository;
import com.example.blogsystem.Repositroy.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BlogService {

    private final BlogRepository blogRepository;
    private final AuthRepository authRepository;
    private final  OpenAiService openAiService;


    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }


    public void addBlog(Integer userId, BlogDTO blogDTO) {
        User user = authRepository.findUserById(userId);
        Blog blog = new Blog();
        blog.setTitle(blogDTO.getTitle());
        blog.setBody(blogDTO.getBody());
        blog.setUser(user);
        blogRepository.save(blog);
    }

    public void updateBlog(Integer id, BlogDTO blogDTO, Integer auth) {
        Blog oldBlog = blogRepository.findBlogById(id);

        if (oldBlog == null)
            throw new ApiException("Blog not found");
        if (!oldBlog.getUser().getId().equals(auth))
            throw new ApiException("Sorry, you do not have the authority to update this blog");

        oldBlog.setTitle(blogDTO.getTitle());
        oldBlog.setBody(blogDTO.getBody());
        blogRepository.save(oldBlog);
    }

    public void deleteBlog(Integer id, Integer auth) {
        Blog blog = blogRepository.findBlogById(id);

        if (blog == null)
            throw new ApiException("Blog not found");
        if (!blog.getUser().getId().equals(auth))
            throw new ApiException("Sorry, you do not have the authority to delete this blog");

        blogRepository.delete(blog);
    }
    public List<Blog> getMyBlogs(Integer userId) {
        User user = authRepository.findUserById(userId);
        return blogRepository.findBlogByUser(user);
    }
//end cred
    public Blog getBlogById(Integer id) {
        Blog blog = blogRepository.findBlogById(id);
        if (blog == null)
            throw new ApiException("Blog not found");
        return blog;
    }

    public Blog getBlogByTitle(String title) {
        Blog blog = blogRepository.findBlogByTitle(title);
        if (blog == null)
            throw new ApiException("Blog not found");
        return blog;
    }

    //extra endpoint
    public List<Blog> sortedByTitle() {
        return blogRepository.findAllByOrderByTitleAsc();
    }

    public List<Blog> getBlogsByKeyword(String keyword) {
        return blogRepository.findBlogByTitleContainingOrBodyContaining(keyword, keyword);
    }

    public Map<String, Integer> getBlogCountByUser(Integer userId) {
        User user = authRepository.findUserById(userId);
        Integer count = blogRepository.countBlogByUser(user);
        return Map.of("total_blogs: ", count);
    }

    //endpoint with ai
    public String getSummary(Integer id) {
        Blog blog = blogRepository.findBlogById(id);
        if (blog == null)
            throw new ApiException("Blog not found");
        return openAiService.generateSummary(blog.getBody());
    }

    public String getTitleSuggestions(Integer id) {
        Blog blog = blogRepository.findBlogById(id);
        if (blog == null)
            throw new ApiException("Blog not found");
        return openAiService.suggestTitles(blog.getBody());
    }
}