package com.example.aggregation.service;

import com.example.aggregation.model.response.UserResponse;
import java.util.List;

public interface UserService {

  List<UserResponse> getUsers();
}
