package com.example.springboot20240820.service.impl;

import com.example.springboot20240820.dao.UserDao;
import com.example.springboot20240820.dao.BookMapper;
import com.example.springboot20240820.pojo.User;
import com.example.springboot20240820.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;

    @Autowired
    private BookMapper bookMapper;
    @Override
    public List<User> getUsers() {
        return userDao.getUsers();
    }

    @Override
    public User getUserById(Integer id) {
        return userDao.getUserById(id);
    }

    @Override
    public User getUserByName(User user) {
        return userDao.getUserByName(user);
    }

    @Override
    public int createUser(User user) {
        return userDao.createUser(user);
    }

    @Override
    public int updateUser(User user) {
        return userDao.updateUser(user);
    }

    @Override
    public int deleteUser(Integer id) {
        return userDao.deleteUser(id);
    }

    @Override
    public User selectBookByID(Integer id) {
        User user = bookMapper.selectBookByID(id);
        return user;
    }

    @Override
    public int createBoot(User user) {
        return userDao.createBoot(user);
    }
}
