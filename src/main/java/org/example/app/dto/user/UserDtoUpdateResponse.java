package org.example.app.dto.user;

import jakarta.servlet.http.HttpServletResponse;
import org.example.app.entity.User;

public record UserDtoUpdateResponse(
        int statusCode,
        boolean success,
        String message,
        User user) {

    public static final String SUCCESS_MESSAGE = "User with id %s has been updated successfully.";
    public static final String FAILURE_MESSAGE = "User with id %s has not been found!";

    public static UserDtoUpdateResponse of(Long id, boolean isUserFound, User userUpdated) {
        if (isUserFound)
            return new UserDtoUpdateResponse(
                    HttpServletResponse.SC_OK,
                    true, SUCCESS_MESSAGE.formatted(id), userUpdated);
        else
            return new UserDtoUpdateResponse(
                    HttpServletResponse.SC_NOT_FOUND,
                    false, FAILURE_MESSAGE.formatted(id), null);
    }
}
