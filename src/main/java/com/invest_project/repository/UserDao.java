package com.invest_project.repository;

import com.invest_project.entites.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDao extends JpaRepository<User,Integer>
{


  Optional<User> findByEmail(String email);




}
