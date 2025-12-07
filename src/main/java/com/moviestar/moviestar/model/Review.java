package com.moviestar.moviestar.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String review;
    private LocalDateTime publishDate;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    //region Constructors

    public Review(){};

    public Review(String review, User user, Movie movie) {
        this.review = review;
        this.publishDate = LocalDateTime.now();
        this.user = user;
        this.movie = movie;
    }

    //endregion

    //region Getters/Setters

    public Long getId() {
        return id;
    }

    public String getReview() {
        return review;
    }

    public LocalDateTime getPublishDate() {
        return publishDate;
    }

    public User getUser() {
        return user;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public void setPublishDate(LocalDateTime publishDate) {
        this.publishDate = publishDate;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    //endregion
}
