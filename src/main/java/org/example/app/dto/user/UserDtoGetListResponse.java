package org.example.app.dto.user;

import jakarta.servlet.http.HttpServletResponse;
import org.example.app.entity.User;

import java.util.Collections;
import java.util.List;

public record UserDtoGetListResponse(
        int statusCode,
        boolean success,
        String message,
        List<User> userList) {

    public static final String SUCCESS_MESSAGE = "User list has been fetched successfully.";
    public static final String FAILURE_MESSAGE = "User list has not been found!";

    public static UserDtoGetListResponse of(boolean isUserListEmpty, List<User> userList) {
        if (isUserListEmpty)
            return new UserDtoGetListResponse(
                    HttpServletResponse.SC_NOT_FOUND,
                    false, FAILURE_MESSAGE, Collections.emptyList());
        else
            return new UserDtoGetListResponse(
                    HttpServletResponse.SC_OK,
                    true, SUCCESS_MESSAGE, userList);
    }
}
