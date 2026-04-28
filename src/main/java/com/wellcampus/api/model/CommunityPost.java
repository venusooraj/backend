package com.wellcampus.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CommunityPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tag;
    @Column(columnDefinition = "TEXT")
    private String text;
    private Integer likes;
    private Integer comments;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public Integer getLikes() { return likes; }
    public void setLikes(Integer likes) { this.likes = likes; }
    public Integer getComments() { return comments; }
    public void setComments(Integer comments) { this.comments = comments; }
}
