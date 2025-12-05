package com.baitap6.services;

import org.springframework.data.domain.Page;
import com.baitap6.entity.User;

import java.util.List;
import java.util.Optional;

public interface IUserService {
    List<User> findAll();

    Optional<User> findById(String s);
//    Page<User> findByUsernameContaining(String username, Pageable pageable);

    List<User> search(String q);

    void deleteById(String s);

    <S extends User> S save(S entity);
}
