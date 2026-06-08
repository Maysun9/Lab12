package com.example.blogsystem.Controller;

import com.example.blogsystem.Api.ApiResponse;
import com.example.blogsystem.DTO.BlogDTO;
import com.example.blogsystem.Model.User;
import com.example.blogsystem.Service.BlogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/blog")
@RequiredArgsConstructor
public class BlogController {

    private final BlogService blogService;

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllBlogs() {
        return ResponseEntity.status(200).body(blogService.getAllBlogs());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addBlog(@AuthenticationPrincipal User user, @RequestBody @Valid BlogDTO blogDTO) {
        blogService.addBlog(user.getId(), blogDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Blog added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBlog(@AuthenticationPrincipal User user, @PathVariable Integer id, @RequestBody @Valid BlogDTO blogDTO) {
        blogService.updateBlog(id, blogDTO, user.getId());
        return ResponseEntity.status(200).body(new ApiResponse("Blog updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBlog(@AuthenticationPrincipal User user, @PathVariable Integer id) {
        blogService.deleteBlog(id, user.getId());
        return ResponseEntity.status(200).body(new ApiResponse("Blog deleted successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getMyBlogs(@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(blogService.getMyBlogs(user.getId()));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getBlogById(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(blogService.getBlogById(id));
    }

    @GetMapping("/get/title/{title}")
    public ResponseEntity<?> getBlogByTitle(@PathVariable String title) {
        return ResponseEntity.status(200).body(blogService.getBlogByTitle(title));
    }

    //extra points
    @GetMapping("/sorted")
    public ResponseEntity<?> getBlogsSortedByTitle() {
        return ResponseEntity.status(200).body(blogService.sortedByTitle());
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<?> getBlogsByKeyword(@PathVariable String keyword) {
        return ResponseEntity.status(200).body(blogService.getBlogsByKeyword(keyword));
    }

    @GetMapping("/count")
    public ResponseEntity<?> getBlogCount(@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(blogService.getBlogCountByUser(user.getId()));
    }
    @GetMapping("/summary/{id}")
    public ResponseEntity<?> getBlogSummary(@AuthenticationPrincipal User user, @PathVariable Integer id) {
        return ResponseEntity.status(200).body(blogService.getSummary(id));
    }

    @GetMapping("/title-suggestion/{id}")
    public ResponseEntity<?> getTitleSuggestions(@AuthenticationPrincipal User user, @PathVariable Integer id) {
        return ResponseEntity.status(200).body(blogService.getTitleSuggestions(id));
    }
}
