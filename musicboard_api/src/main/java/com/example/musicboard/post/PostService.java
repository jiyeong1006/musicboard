package com.example.musicboard.post;

import com.example.musicboard.user.User;
import com.example.musicboard.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final PostLikeRepository postLikeRepository;

    public void write(String title, String content, String username){
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자"));
        postRepository.save(new Post(title, content, author));
    }

    public List<Post> findAll(){
        return postRepository.findAllByOrderByIdDesc();
    }

    public Post findById(Long id){
        return postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글"));
    }

    public void toggleLike(Long postId, String username){
        Post post = findById(postId);
        User user = userRepository.findByUsername(username)
                .orElseThrow(()-> new IllegalArgumentException("존재하지 않는 사용자"));
        postLikeRepository.findByPostAndUser(post, user)
                .ifPresentOrElse(
                        postLikeRepository::delete,
                        () -> postLikeRepository.save(new PostLike(post,user))
                );
    }

    public long countLikes(Long postId){
        return postLikeRepository.countByPost(findById(postId));
    }
}
