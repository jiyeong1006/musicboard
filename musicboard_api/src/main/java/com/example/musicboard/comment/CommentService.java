package com.example.musicboard.comment;

import com.example.musicboard.post.Post;
import com.example.musicboard.post.PostService;
import com.example.musicboard.user.User;
import com.example.musicboard.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostService postService;
    private final UserRepository userRepository;

    public void write(Long postId, String content, String username){
        Post post = postService.findById(postId);
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자"));

        commentRepository.save(new Comment(content,post,author));
    }

    public List<Comment> findByPost(Post post){
        return commentRepository.findByPostOrderByIdAsc(post);
    }

}
