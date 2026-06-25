package com.dev.sayan.learncode.grpccrudapiproject.mappers;

import com.dev.sayan.learncode.grpccrudapiproject.entity.BlogEntity;
import com.sayan.models.sec01.Blog;
import org.springframework.stereotype.Component;

@Component
public class BlogMapper {

    public BlogEntity toEntity(Blog blog){
        BlogEntity blogEntity = BlogEntity.builder()
                .blogName(blog.getBlogName())
                .blogOwner(blog.getBlogOwner())
                .build();
        return blogEntity;
    }

    public Blog toBlog(BlogEntity blogEntity){
        Blog blog = Blog.newBuilder()
                .setBlogId(blogEntity.getBlogId())
                .setBlogName(blogEntity.getBlogName())
                .setBlogOwner(blogEntity.getBlogOwner())
                .build();
        return blog;
    }
}
