package com.example.springbootcruduser.repository;

import com.example.springbootcruduser.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>{

}
