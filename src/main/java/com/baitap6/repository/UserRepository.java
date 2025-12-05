package com.baitap6.repository;

import com.baitap6.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface UserRepository extends JpaRepository<User, String> {
    List<User> findUsersByUsernameContainingIgnoreCaseOrFullNameContainingIgnoreCase(String username, String fullName);

}
