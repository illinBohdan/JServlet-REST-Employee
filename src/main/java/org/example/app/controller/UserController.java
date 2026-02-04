package org.example.app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.app.dto.user.*;
import org.example.app.entity.User;
import org.example.app.service.user.UserService;
import org.example.app.service.user.UserServiceImpl;


import java.io.IOException;
import java.util.Collections;
import java.util.List;

// має бути в /api/v1/users/*
// для отримання ресурсу за певним id
@WebServlet("/api/v1/users/*")
public class UserController extends HttpServlet {

    private UserService service;
    private ObjectMapper objectMapper;
    private static final String CONTENT_TYPE = "application/json";

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.service = new UserServiceImpl();
        objectMapper = new ObjectMapper();
        super.init(config);
    }

    // Створення даних
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try (ServletInputStream in = req.getInputStream()) {
            UserDtoRequest userDtoRequest =
                    this.objectMapper.readValue(in, UserDtoRequest.class);
            User user = this.service.create(userDtoRequest);
            String json;
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.setContentType(CONTENT_TYPE);
            if (user != null) {
                json = this.objectMapper.writeValueAsString(
                        UserDtoCreateResponse.of(true, user)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream out = resp.getOutputStream()) {
                    out.println(json);
                    out.flush();
                }
            } else {
                json = this.objectMapper.writeValueAsString(
                        UserDtoCreateResponse.of(false, null)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream out = resp.getOutputStream()) {
                    out.println(json);
                    out.flush();
                }
            }
        }
    }

    // Отримання даних
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String uri = req.getRequestURI();
        String[] uriParts = uri.split("/");
        String pathValue = uriParts[uriParts.length - 1];

        // Отримання даних за id
        if (pathValue != null && !pathValue.isEmpty() && !pathValue.equals("users")) {
            User user = this.service.getById(Long.parseLong(pathValue));
            String json;
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.setContentType(CONTENT_TYPE);
            if (user != null) {
                json = this.objectMapper.writeValueAsString(
                        UserDtoGetByIdResponse.of(Long.parseLong(pathValue),
                                true, user)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream out = resp.getOutputStream()) {
                    out.println(json);
                    out.flush();
                }
            } else {
                json = this.objectMapper.writeValueAsString(
                        UserDtoGetByIdResponse.of(Long.parseLong(pathValue),
                                false, null)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream out = resp.getOutputStream()) {
                    out.println(json);
                    out.flush();
                }
            }
        }

        // Отримання всіх даних
        if (pathValue != null && pathValue.equals("users")) {
            List<User> list = this.service.getAll();
            String json;
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.setContentType(CONTENT_TYPE);
            if (list.isEmpty()) {
                json = this.objectMapper.writeValueAsString(
                        UserDtoGetListResponse.of(true,
                                Collections.emptyList())
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream out = resp.getOutputStream()) {
                    out.println(json);
                    out.flush();
                }
            } else {
                json = this.objectMapper.writeValueAsString(
                        UserDtoGetListResponse.of(false,
                                list)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream out = resp.getOutputStream()) {
                    out.println(json);
                    out.flush();
                }
            }
        }
    }

    // Оновлення даних за id
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String uri = req.getRequestURI();
        String[] uriParts = uri.split("/");
        String pathValue = uriParts[uriParts.length - 1];
        if (pathValue != null && !pathValue.isEmpty()) {
            try (ServletInputStream in = req.getInputStream()) {
                Long userIdToUpdate = Long.parseLong(pathValue);
                UserDtoRequest userDtoRequest =
                        this.objectMapper.readValue(in, UserDtoRequest.class);
                User userToUpdate = service.getById(userIdToUpdate);
                if (userToUpdate != null) {
                    User userUpdated = this.service.update(userIdToUpdate,
                            userDtoRequest);
                    String json = this.objectMapper.writeValueAsString(
                            UserDtoUpdateResponse.of(userIdToUpdate,
                                    true, userUpdated)
                    );
                    resp.setStatus(HttpServletResponse.SC_OK);
                    resp.setContentType(CONTENT_TYPE);
                    resp.setContentLength(json.length());
                    try (ServletOutputStream out = resp.getOutputStream()) {
                        out.println(json);
                        out.flush();
                    }
                } else {
                    String json = this.objectMapper.writeValueAsString(
                            UserDtoUpdateResponse.of(userIdToUpdate,
                                    false, null)
                    );
                    resp.setStatus(HttpServletResponse.SC_OK);
                    resp.setContentType(CONTENT_TYPE);
                    resp.setContentLength(json.length());
                    try (ServletOutputStream out = resp.getOutputStream()) {
                        out.println(json);
                        out.flush();
                    }
                }
            }
        }
    }

    // Видалення даних за id
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String uri = req.getRequestURI();
        String[] uriParts = uri.split("/");
        String pathValue = uriParts[uriParts.length - 1];
        if (pathValue != null && !pathValue.isEmpty()) {
            Long userDeleteId = Long.parseLong(pathValue);
            boolean isUserDeleted =
                    this.service.deleteById(userDeleteId);
            String json;
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.setContentType(CONTENT_TYPE);
            if (isUserDeleted) {
                json = this.objectMapper.writeValueAsString(
                        UserDtoDeleteResponse.of(userDeleteId,
                                true)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream out = resp.getOutputStream()) {
                    out.println(json);
                    out.flush();
                }
            } else {
                json = this.objectMapper.writeValueAsString(
                        UserDtoDeleteResponse.of(userDeleteId,
                                false)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream out = resp.getOutputStream()) {
                    out.println(json);
                    out.flush();
                }
            }
        }
    }
}
