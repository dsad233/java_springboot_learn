package com.example.posts.interfaces;

import com.example.posts.dto.request.CreatePostDto;
import com.example.posts.dto.request.UpdatePostDto;
import com.example.posts.dto.response.PostfindDto;

import java.util.List;

public interface IPostsService {
    void create(String userId, CreatePostDto createPostDto);
    // 게시글 전체 조회
    List<PostfindDto> find();
    // 게시글 상세 조회
    PostfindDto findOne(String id);
    // 게시글 수정
    void update(String id, String userId, UpdatePostDto updatePostDto);
    // 게시글 삭제
    void delete(String id, String userId);
}
