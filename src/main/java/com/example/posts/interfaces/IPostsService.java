package com.example.posts.interfaces;

import com.example.common.libs.entities.Post;
import com.example.posts.dto.request.CreatePostDto;
import com.example.posts.dto.request.UpdatePostDto;

import java.util.List;

public interface IPostsService {
    void create(String userId, CreatePostDto createPostDto);
    List<Post> find();
    void update(String id, String userId, UpdatePostDto updatePostDto);
    void delete(String id, String userId);
}
