package com.example.posts;

import com.example.common.libs.entities.Post;
import com.example.common.libs.entities.User;
import com.example.posts.dto.request.CreatePostDto;
import com.example.posts.dto.request.UpdatePostDto;
import com.example.posts.dto.response.PostfindDto;
import com.example.posts.interfaces.IPostsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostsService implements IPostsService {
    private final PostsRepository postsRepository;
    // 게시글 생성
    @Override
    public void create(String userId, CreatePostDto createPostDto) {
        Optional<User> user = this.postsRepository.findByUserId(userId);

        if(user.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 유저 입니다. 다시 요청해 주세요.");
        }

        this.postsRepository.save(Post.builder().title(createPostDto.getTitle()).content(createPostDto.getContent()).user(user.get()).build());
    }

    // 게시글 전체 조회
    @Override
    public List<PostfindDto> find(){
        return this.postsRepository.findAll().stream().map(post -> new PostfindDto(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        )).collect(Collectors.toList());
    }

    // 게시글 상세 조회
    @Override
    public PostfindDto findOne(String id){
        Optional<Post> post = this.postsRepository.findById(id);

        if(post.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 게시글 입니다. 다시 요청해 주세요.");
        }

        return post.map(posts -> new PostfindDto(
                posts.getId(),
                posts.getTitle(),
                posts.getContent(),
                posts.getCreatedAt(),
                posts.getUpdatedAt()
        )).get();
    }

    // 게시글 수정
    @Override
    public void update(String id, String userId, UpdatePostDto updatePostDto){
        Optional<User> user = this.postsRepository.findByUserId(userId);

        if(user.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 유저 입니다. 다시 요청해 주세요.");
        }

        Optional<Post> post = this.postsRepository.findById(id);

        if(post.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 게시글 입니다.");
        }

        if(!post.get().getUser().getId().equals(userId)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다.");
        }

        this.postsRepository.update(id, updatePostDto.getTitle(), updatePostDto.getContent());
    }

    // 게시글 삭제
    @Override
    public void delete(String id, String userId) {
        Optional<User> user = this.postsRepository.findByUserId(userId);

        if(user.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 유저 입니다. 다시 요청해 주세요.");
        }

        Optional<Post> post = this.postsRepository.findById(id);

        if(post.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 게시글 입니다.");
        }

        if(!post.get().getUser().getId().equals(userId)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제 권한이 없습니다.");
        }

        this.postsRepository.delete(id);
    }
}
