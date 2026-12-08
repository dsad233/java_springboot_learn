package com.example.posts;

import com.example.common.libs.entities.Post;
import com.example.common.libs.entities.User;
import io.lettuce.core.dynamic.annotation.Param;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PostsRepository extends JpaRepository<Post, String> {
    @Query("select u from User u where u.id = :userId")
    Optional<User> findByUserId(@Param("userId") String userId);

    @Transactional
    @Modifying
    @Query("update Post p set p.title = :title, p.content = :content where p.id = :id")
    void update(@Param("id") String id, @Param("title") String title, @Param("content") String content);

    @Transactional
    @Modifying
    @Query("delete from Post p where p.id = :id")
    void delete(@Param("id") String id);
}
