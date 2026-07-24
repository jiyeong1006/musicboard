package com.example.musicboard.post;

import com.example.musicboard.comment.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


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

    @PostMapping("/posts/{id}/like")
    public String like(@PathVariable Long id, Authentication authentication){
        postService.toggleLike(id, authentication.getName());
        return "redirect:/posts/" + id;
    }
}











