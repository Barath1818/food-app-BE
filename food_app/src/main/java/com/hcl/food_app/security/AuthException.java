package com.hcl.food_app.security;

public class AuthException extends RuntimeException {
    public AuthException(String message) { super(message); }
}