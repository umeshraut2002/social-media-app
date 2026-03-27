package com.socialmedia.app.dto.post;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostCreateRequest {

    @Size(max = 500)
    private String caption;
}
