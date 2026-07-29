package com.example.musicboard.comment;

import lombok.Getter;

@Getter
public class CommentResponse {
    private Long id;
    private String content;
    private String authorNickname;

    public CommentResponse(Comment comment) {
        this.id = comment.getId();
        this.content = comment.getContent();
        this.authorNickname = comment.getAuthor().getNickname();
    }
}
