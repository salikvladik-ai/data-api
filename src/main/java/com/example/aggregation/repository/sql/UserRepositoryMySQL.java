package com.example.aggregation.repository.sql;

import com.example.aggregation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositoryMySQL extends JpaRepository<User, String> {

}
