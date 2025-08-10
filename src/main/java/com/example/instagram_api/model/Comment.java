package com.example.instagram_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "comment")
public class Comment {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Integer id;

        // The post this comment belongs to
        @ManyToOne
        @JoinColumn(name = "post_id", nullable = false)
        private Post post;

        // Who made the comment
        @ManyToOne
        @JoinColumn(name = "user_id", nullable = false)
        private User user;

        @NotNull
        private String content;

        // Users who liked this comment
        @ManyToMany
        @JoinTable(
                name = "comment_likes",
                joinColumns = @JoinColumn(name = "comment_id"),
                inverseJoinColumns = @JoinColumn(name = "user_id")
        )
        private Set<User> likedByUsers = new HashSet<>();

        private LocalDateTime createdAt;
    }
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    private Integer id;
//
//    // Who made the comment
//    @ManyToOne
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;
//
//    @NotNull
//    private String content;
//
//    // Users who liked this comment
//    @ManyToMany
//    @JoinTable(
//            name = "comment_likes",
//            joinColumns = @JoinColumn(name = "comment_id"),
//            inverseJoinColumns = @JoinColumn(name = "user_id")
//    )
//    private Set<User> likedByUsers = new HashSet<>();
//
//    private LocalDateTime createdAt;
//
//
