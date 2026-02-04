package org.example.app.dto.user;

import jakarta.servlet.http.HttpServletResponse;
import org.example.app.entity.User;

public record UserDtoGetByIdResponse(
        int statusCode,
        boolean success,
        String message,
        User user) {

    public static final String SUCCESS_MESSAGE = "User with id %s has been fetched successfully.";
    public static final String FAILURE_MESSAGE = "User with id %s has not been found!";

    public static UserDtoGetByIdResponse of(Long id, boolean isUserFound, User user) {
        if (isUserFound)
            return new UserDtoGetByIdResponse(
                    HttpServletResponse.SC_OK,
                    true, SUCCESS_MESSAGE.formatted(id), user);
        else
            return new UserDtoGetByIdResponse(
                    HttpServletResponse.SC_NOT_FOUND,
                    false, FAILURE_MESSAGE.formatted(id), null);
    }
}
