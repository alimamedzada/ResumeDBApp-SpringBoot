package com.company.service.impl;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.company.entity.User;
import com.company.repository.UserRepository;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import com.company.service.inter.UserServiceInter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class UserServiceImpl implements UserServiceInter {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<User> getAll(String name, String surname, Integer nationalityId) {
        return userRepository.findByNameAndSurnameAndNationalityId(name, surname, nationalityId);
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public boolean updateUser(User u) {
        userRepository.save(u);
        return true;
    }

    private final BCrypt.Hasher crypt = BCrypt.withDefaults();

    @Override
    public boolean addUser(User u) {
        u.setPassword(crypt.hashToString(4, u.getPassword().toCharArray()));
        userRepository.save(u);
        return true;
    }

    @Override
    public User getById(Integer userId) {
        return userRepository.findById(userId).orElse(null);
    }

    @Override
    public boolean removeUser(Integer id) {
        userRepository.deleteById(id);
        return true;
    }

    @Override
    public User findByEmail(String email) {

        return userRepository.findByEmail(email);
    }

    @Override
    public User findByEmailAndPassword(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }
}
