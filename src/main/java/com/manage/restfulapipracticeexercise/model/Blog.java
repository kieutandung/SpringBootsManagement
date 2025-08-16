package com.manage.restfulapipracticeexercise.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "blog")
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;
    private String title, content, author, createdDate;
    @OneToMany(mappedBy = "blog",cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Tag> tags;

    public Blog(Long postId, String title, String content, String author, String createdDate, List<Tag> tags) {
        this.postId = postId;
        this.title = title;
        this.content = content;
        this.author = author;
        this.createdDate = createdDate;
        this.tags = tags;
    }

    public Blog() {
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
}
