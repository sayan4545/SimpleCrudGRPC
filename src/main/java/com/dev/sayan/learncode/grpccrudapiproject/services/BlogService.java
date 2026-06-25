package com.dev.sayan.learncode.grpccrudapiproject.services;

import com.dev.sayan.learncode.grpccrudapiproject.entity.BlogEntity;
import com.dev.sayan.learncode.grpccrudapiproject.mappers.BlogMapper;
import com.dev.sayan.learncode.grpccrudapiproject.repository.BlogRepository;
import com.google.protobuf.Empty;
import com.sayan.models.sec01.*;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class BlogService extends BlogServiceGrpc.BlogServiceImplBase {

    private final BlogRepository blogRepository;
    private final BlogMapper blogMapper;


    @Override
    public void createBlog(BlogRequest request, StreamObserver<BlogResponse> responseObserver) {
        var blog = request.getBlog();
        BlogEntity toBeSaved = blogMapper.toEntity(blog);
        blogRepository.save(toBeSaved);
        Blog savedProto = blogMapper.toBlog(toBeSaved);
        var response = BlogResponse.newBuilder()
                .setBlog(savedProto).build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getBlogById(BlogIdRequest request, StreamObserver<BlogResponse> responseObserver) {
        BlogEntity blogEntity = blogRepository.findById(request.getBlogId())
                .orElseThrow(()-> new RuntimeException("No blog present with the id"));
        Blog blog = blogMapper.toBlog(blogEntity);
        var response = BlogResponse.newBuilder()
                .setBlog(blog)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void listBlogsByOwner(BlogOwnerName request, StreamObserver<BlogListResponse> responseObserver) {
        String blogOwnerName = request.getBlogOwner();
        List<BlogEntity> listOfBlogs = blogRepository.findByBlogOwner(blogOwnerName);
        List<Blog> blogList = listOfBlogs.stream()
                .map(blogMapper::toBlog)
                .toList();
        var response = BlogListResponse.newBuilder()
                .addAllBlogs(blogList)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void deleteBlogByBlogId(BlogIdRequest request, StreamObserver<Empty> responseObserver) {
        BlogEntity blogEntity = blogRepository.findById(request.getBlogId())
                .orElseThrow(()-> new RuntimeException("No blog exist by the id"));
        blogRepository.deleteById(request.getBlogId());
        //var response = Empty.getDefaultInstance();
        responseObserver.onNext(Empty.getDefaultInstance());
        responseObserver.onCompleted();
    }
}
