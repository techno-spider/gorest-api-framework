package com.automation.endpoints;

public final class UserEndPoints {

    private UserEndPoints() {}

    public static final String USERS = "/users";
    public static final String POSTS = "/posts";
    public static final String COMMENTS = "/comments";

    public static final String USER_BY_ID = "/users/{id}";
    public static final String POST_BY_ID = "/posts/{id}";
}
