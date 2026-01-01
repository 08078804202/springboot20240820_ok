package com.example.springboot20240820.controller;

import com.example.springboot20240820.pojo.ResponseData;
import com.example.springboot20240820.pojo.User;
import com.example.springboot20240820.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@ResponseBody
@RequestMapping("/user")
@Slf4j
@Api(tags = "用户的增删改查")
public class UserController {
    @Autowired
    private UserService userService;

    private ResponseData responseData;

    @ApiOperation("查询所有用户")
    @RequestMapping("/getUsers")
    public List<User> getUsers(){
      return   userService.getUsers();
    }

    @ApiOperation("id查询用户方法1")
    @RequestMapping("/getUserById1")
    public User getUserById1(@Param("id") Integer id){
        return userService.getUserById(id);
    }

    @ApiOperation("id查询用户方法2")
    @RequestMapping("/getUserById/{id}")
    public User getUserById(@PathVariable("id") Integer id){
        return userService.getUserById(id);
    }

    @ApiOperation("name查询用户方法")
    @RequestMapping(value = "/getUserByName",method = RequestMethod.POST)
    public User getUserByName(@RequestBody User user){
        return userService.getUserByName(user);
    }

    @ApiOperation("创建新用户方法")
    @RequestMapping(value = "/createUser",method = RequestMethod.POST)
    @ResponseBody
    public int createUser(@RequestBody User user){
        System.out.println(user);
        int i = userService.createUser(user);
        return i;
    }

    @ApiOperation("修改用户方法")
    @RequestMapping(value = "/updateUser",method = RequestMethod.PUT)
    @ResponseBody
    public int updateUser(@RequestBody User user) {
        int b = userService.updateUser(user);
        return b;
    }

    @ApiOperation("id删除用户方法")
    @RequestMapping(value = "/deleteUser/{id}", method = RequestMethod.DELETE)
    public int deleteUser(@PathVariable("id") Integer id){
        int b = userService.deleteUser(id);
        return b;
    }
}
