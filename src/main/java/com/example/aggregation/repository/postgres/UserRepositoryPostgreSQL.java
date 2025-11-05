package com.example.aggregation.repository.postgres;

import com.example.aggregation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositoryPostgreSQL extends JpaRepository<User, String> {

}
