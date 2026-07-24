package com.example.musicboard.post;

import com.example.musicboard.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PostLikeRepository extends JpaRepository<PostLike, Long>{
    Optional<PostLike> findByPostAndUser(Post post, User user);
    long countByPost(Post post);
}
