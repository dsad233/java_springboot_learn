package com.example.posts;

import com.example.common.annotations.ReqUser;
import com.example.common.dto.RequestUser;
import com.example.common.dto.ResponseDto;
import com.example.common.libs.entities.Post;
import com.example.posts.dto.request.CreatePostDto;
import com.example.posts.dto.request.UpdatePostDto;
import com.example.posts.interfaces.IPostsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("posts")
@RequiredArgsConstructor
public class PostsController {
    private final IPostsService iPostsService;

    // 게시글 생성
    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ResponseDto> create(@ReqUser RequestUser requestUser, @RequestBody CreatePostDto createPostDto) {
        this.iPostsService.create(requestUser.getId(), createPostDto);

        ResponseDto responseDto = new ResponseDto();
        responseDto.setStatusCode(HttpStatus.CREATED.value());
        responseDto.setMessage("Success");
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    // 게시글 전체 조회
    @GetMapping("")
    @ResponseStatus(HttpStatus.OK)
    public List<Post> findAll() {
        return this.iPostsService.find();
    }

    // 게시글 수정
    @PatchMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<ResponseDto> update(@PathVariable("id") String id, @ReqUser RequestUser requestUser, @RequestBody UpdatePostDto updatePostDto) {
        this.iPostsService.update(id, requestUser.getId(), updatePostDto);

        ResponseDto responseDto = new ResponseDto();
        responseDto.setStatusCode(HttpStatus.OK.value());
        responseDto.setMessage("update done.");
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }

    // 게시글 삭제
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<ResponseDto> delete(@PathVariable("id") String id, @ReqUser RequestUser requestUser) {
        this.iPostsService.delete(id, requestUser.getId());

        ResponseDto responseDto = new ResponseDto();
        responseDto.setStatusCode(HttpStatus.OK.value());
        responseDto.setMessage("delete done.");
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }
}
