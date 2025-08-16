package com.manage.restfulapipracticeexercise.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "tag")
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tagId;
    private String text;
    @ManyToOne
    @JoinColumn(name = "postId")
    @JsonBackReference
    private Blog blog;

    public Tag(Long tagId, String text, Blog blog) {
        this.tagId = tagId;
        this.text = text;
        this.blog = blog;
    }

    public Tag() {
    }

    public Blog getBlog() {
        return blog;
    }

    public void setBlog(Blog blog) {
        this.blog = blog;
    }

    public Long getTagId() {
        return tagId;
    }

    public void setTagId(Long tagId) {
        this.tagId = tagId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
