package com.fdmgroup.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.library.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
