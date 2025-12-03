package com.moviestar.moviestar.exceptions;

public class NotFoundResourceException extends RuntimeException{
    public NotFoundResourceException(String e) {
        super(e);
    }
}
