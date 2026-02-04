package org.example.app.dto.user;

import jakarta.servlet.http.HttpServletResponse;

public record UserDtoDeleteResponse(
        int statusCode,
        boolean success,
        String message) {

    public static final String SUCCESS_MESSAGE = "User with id %s has been deleted successfully.";
    public static final String FAILURE_MESSAGE = "User with id %s has not been found!";

    public static UserDtoDeleteResponse of(Long id, boolean isUserFound) {
        if (isUserFound)
            return new UserDtoDeleteResponse(
                    HttpServletResponse.SC_OK,
                    true, SUCCESS_MESSAGE.formatted(id));
        else
            return new UserDtoDeleteResponse(
                    HttpServletResponse.SC_NOT_FOUND,
                    false, FAILURE_MESSAGE.formatted(id));
    }
}
