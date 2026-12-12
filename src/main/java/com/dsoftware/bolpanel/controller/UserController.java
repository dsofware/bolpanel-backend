package com.dsoftware.bolpanel.controller;

import com.dsoftware.bolpanel.dto.request.UserCreationRequest;
import com.dsoftware.bolpanel.dto.response.ApiResponse;
import com.dsoftware.bolpanel.entity.User;
import com.dsoftware.bolpanel.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;

    @PostMapping()
    ApiResponse<User> createUser(@RequestBody UserCreationRequest request) {
        ApiResponse<User> apiResponse = new ApiResponse<>();

        log.info(request.toString());

        apiResponse.setData(userService.createUser(request));

        return apiResponse;
    }

    @GetMapping("/{userId}")
    ApiResponse<User> getUser(@PathVariable("userId") String userId) {
        ApiResponse<User> apiResponse = new ApiResponse<>();

        apiResponse.setData(userService.getUser(userId));

        return apiResponse;
    }

//    @GetMapping()
//    ApiResponse<User> getListUser() {
//        ApiResponse<User> apiResponse = new ApiResponse<>();
//
//        apiResponse.setData(userService.getUsers());
//
//        return apiResponse;
//    }
}
