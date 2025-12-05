package com.baitap6.services.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.baitap6.entity.User;
import com.baitap6.repository.UserRepository;
import com.baitap6.services.IUserService;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService {
    @Autowired private UserRepository userRepo;

    @Override
    public List<User> findAll() {
        return userRepo.findAll();
    }

    @Override
    public Optional<User> findById(String s) {
        return userRepo.findById(s);
    }

    @Override
    public List<User> search(String q) {
        return userRepo.findUsersByUsernameContainingIgnoreCaseOrFullNameContainingIgnoreCase(q, q);
    }

    @Override
    public void deleteById(String s) {
        userRepo.deleteById(s);
    }

    @Override
    public <S extends User> S save(S entity) {
        return userRepo.save(entity);
    }
}
