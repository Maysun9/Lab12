package com.example.blogsystem.DTO;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BlogDTO {

    @NotEmpty(message = "title must not be empty")
    private String title;

    @NotEmpty(message = "body must not be empty")
    private String body;
}