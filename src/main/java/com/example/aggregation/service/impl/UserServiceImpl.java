package com.example.aggregation.service.impl;

import com.example.aggregation.entity.User;
import com.example.aggregation.model.response.UserResponse;
import com.example.aggregation.repository.sql.UserRepositoryMySQL;
import com.example.aggregation.repository.postgres.UserRepositoryPostgreSQL;
import com.example.aggregation.service.UserService;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

  private final UserRepositoryMySQL userRepositoryMySQL;
  private final UserRepositoryPostgreSQL userRepositoryPostgreSQL;

  @Override
  public List<UserResponse> getUsers() {
    var usersFromMySQL = userRepositoryMySQL.findAll();
    var usersFromPostgreSQL = userRepositoryPostgreSQL.findAll();

    List<User> usersFromDbs = new ArrayList<>();
    usersFromDbs.addAll(usersFromMySQL);
    usersFromDbs.addAll(usersFromPostgreSQL);

    List<UserResponse> users = new ArrayList<>();
    usersFromDbs.forEach(user -> users.add(UserResponse.builder()
            .userId(user.getId())
            .name(user.getName())
            .surname(user.getSurname())
            .username(user.getSurname())
        .build()));

    return users;
  }
}
