package com.example.posts;

import com.example.common.libs.entities.Post;
import com.example.common.libs.entities.User;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PostsRepository extends JpaRepository<Post, String> {
    @Query("select u from User u where u.id = :userId")
    Optional<User> findByUserId(@Param("userId") String userId);
}
