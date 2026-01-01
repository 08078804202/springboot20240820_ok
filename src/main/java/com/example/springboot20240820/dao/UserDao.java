package com.example.springboot20240820.dao;

import com.example.springboot20240820.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Repository
@Mapper
public interface UserDao {
    public List<User> getUsers();
    public User getUserById(Integer id);

    public User getUserByName(User  user);

    public int createUser(User user);

    public int updateUser(User user);

    public int deleteUser(Integer id);

    @Insert("insert into user VALUES (null,#{name},#{pwd},#{perms},#{age})")
//    @Insert("insert into test.user(name,pwd,perms,age) values (#{name},#{pwd},#{perms},#{age})")
    public int createBoot(User user);
}
