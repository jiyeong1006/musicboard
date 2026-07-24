package com.example.musicboard.comment;

import com.example.musicboard.post.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment,Long>{
    List<Comment> findByPostOrderByIdAsc(Post post);
}
