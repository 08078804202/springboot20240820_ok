package com.example.springboot20240820.service;

import com.example.springboot20240820.pojo.User;

import java.util.List;

public interface UserService {
    public List<User> getUsers();
    public User getUserById(Integer id);

    public User getUserByName(User  user);

    public int createUser(User user);

    public int updateUser(User user);

    public int deleteUser(Integer id);

    public User selectBookByID(Integer id);

    public int createBoot(User user);

}
