package com.example.aggregation.controller;

import com.example.aggregation.controller.api.UsersControllerApi;
import com.example.aggregation.model.response.UserResponse;
import com.example.aggregation.service.UserService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
public class UsersController implements UsersControllerApi {

  private final UserService userService;

  @Override
  public List<UserResponse> getUsers() {
    return userService.getUsers();
  }
}
