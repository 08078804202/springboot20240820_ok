package com.example.springboot20240820.controller;

import com.example.springboot20240820.pojo.User;
import com.example.springboot20240820.service.UserService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Map;


@Controller
public class BookController {
    @Value("${mayikt.userName}")
    private String name;






    private UserService userService;

    @Value("${spring.datasource.type}")
    private String server;

    @RequestMapping("/getBook")
    @ResponseBody
    public String getServer(){
        return server;
    }

    @RequestMapping("/freemarkerIndex")
    public String index(Map<String,Object> data) {
        data.put("name","gao123");
        return "freemarkerIndex";
    }

    @RequestMapping(value = "/selectBookByID",method = RequestMethod.GET)
    @ResponseBody
    public User selectBookByID(@Param("id") Integer id){
        System.out.println(id);
        return userService.selectBookByID(id);
    }

    @RequestMapping(value = "/createBoot",method = RequestMethod.POST)
    @ResponseBody
    public int createBoot(@RequestBody User user){
        System.out.println(user);
        return userService.createBoot(user);
    }
}
