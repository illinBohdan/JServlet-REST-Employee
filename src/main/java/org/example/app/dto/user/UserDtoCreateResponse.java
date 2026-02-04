package org.example.app.dto.user;

import jakarta.servlet.http.HttpServletResponse;
import org.example.app.entity.User;

public record UserDtoCreateResponse(
        int statusCode,
        boolean success,
        String message,
        User user) {

    public static final String SUCCESS_MESSAGE = "User has been created successfully.";
    public static final String FAILURE_MESSAGE = "User has not been created!";

    public static UserDtoCreateResponse of(boolean isUserCreated, User user) {
        if (isUserCreated)
            return new UserDtoCreateResponse(
                    HttpServletResponse.SC_OK,
                    true, SUCCESS_MESSAGE, user);
        else
            return new UserDtoCreateResponse(
                    HttpServletResponse.SC_NO_CONTENT,
                    false, FAILURE_MESSAGE, null);
    }
}
