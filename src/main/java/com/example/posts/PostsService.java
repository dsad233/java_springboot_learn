package com.example.posts;

import com.example.common.libs.entities.Post;
import com.example.posts.dto.request.CreatePostDto;
import com.example.posts.interfaces.IPostsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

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

    @Override
    public List<Post> find(){
        return this.postsRepository.findAll();
    }
}
