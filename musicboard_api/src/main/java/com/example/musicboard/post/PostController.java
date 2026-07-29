package com.example.musicboard.post;

import com.example.musicboard.comment.Comment;
import com.example.musicboard.comment.CommentResponse;
import com.example.musicboard.comment.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final CommentService commentService;
    private final PostMapper postMapper;

    @GetMapping("/posts")
    public String list(Model model){
        model.addAttribute("posts",postService.findAll());
        return "post/list";
    }

    @GetMapping("/posts/new")
    public String writeForm(){
        return "post/form";
    }

    @PostMapping("/posts")
    public String write(@RequestParam String title,
                        @RequestParam String content,
                        Authentication authentication){
        postService.write(title, content, authentication.getName());
        return "redirect:/posts";
    }

    @GetMapping("/posts/{id}")
    public String detail(@PathVariable Long id, Model model){
        Post post = postService.findById(id);
        model.addAttribute("post",post);
        model.addAttribute("comments", commentService.findByPost(post));
        model.addAttribute("likeCount", postService.countLikes(id));
        return "post/detail";
    }

    //테스트용 메소드
    @GetMapping("/posts/compare")
    public String compare(Model model){
        model.addAttribute("jpaResult", postService.findAll());
        model.addAttribute("mybatisResult", postMapper.findAllMyBatis());
        return "post/compare";
    }

    @PostMapping("/posts/{id}/comments")
    public String writeComment(@PathVariable Long id,
                               @RequestParam String content,
                               Authentication authentication ){
        commentService.write(id, content, authentication.getName());
        return "redirect:/posts/" + id;
    }

    @GetMapping("/api/posts/{id}/comments")
    @ResponseBody
    public List<CommentResponse> commentsJson(@PathVariable Long id){
        Post post = postService.findById(id);
        return commentService.findByPost(post).stream()
                .map(CommentResponse::new)
                .toList();
    }

    @PostMapping("api/posts/{id}/comments")
    @ResponseBody
    public CommentResponse writeCommentJson(@PathVariable Long id,
                                            @RequestParam String content,
                                            Authentication authentication){
        commentService.write(id, content, authentication.getName());
        Post post = postService.findById(id);
        List<Comment> comments = commentService.findByPost(post);
        Comment newComment = comments.get(comments.size() - 1);
        return new CommentResponse(newComment);
    }

    @PostMapping("/posts/{id}/like")
    public String like(@PathVariable Long id, Authentication authentication){
        postService.toggleLike(id, authentication.getName());
        return "redirect:/posts/" + id;
    }

    @GetMapping("/api/posts")
    @ResponseBody
    public List<PostResponse> listJson(){
        return postService.findAll().stream()
                .map(post -> new PostResponse(post, postService.countLikes(post.getId())))
                .toList();
    }

    @GetMapping("/api/posts/{id}")
    @ResponseBody
    public PostResponse detailJson(@PathVariable Long id){
        Post post = postService.findById(id);
        long likeCount = postService.countLikes(id);
        return new PostResponse(post, likeCount);
    }

    @PostMapping("/api/posts/{id}/like")
    @ResponseBody
    public long likeJson(@PathVariable Long id, Authentication authentication){
        postService.toggleLike(id, authentication.getName());
        return postService.countLikes(id);
    }

    @PostMapping("/api/posts")
    @ResponseBody
    public PostResponse writeJson(@RequestParam String title,
                                  @RequestParam String content,
                                  Authentication authentication){
        postService.write(title, content, authentication.getName());
        Post newPost = postService.findAll().get(0); //방금 쓴 글이 최신순 첫번째
        return new PostResponse(newPost,0);
    }
}











