package com.example.springboot20240820.controller;


import com.example.springboot20240820.pojo.User;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class JdbcTemplateController {

    /*
     * 实例化jdbc
     * JdbcTemplate 是springboot的自带函数
     * */
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @RequestMapping(value = "/jdbcTemplateUpdate",method = RequestMethod.PUT)
    @ResponseBody
    public int jdbcTemplateUpdate(@RequestBody User user){
        System.out.println(user.getName()+"/"+user.getPwd()+"/"+user.getId());
        /*
         * 调用jdbc的方法对数据库修改  CUD 都是用update  更新
         * */
        int update = jdbcTemplate.update("update user set name=? ,pwd=? where id=?",user.getName(),user.getPwd(),user.getId());
        return update;
    }

    @RequestMapping(value = "/jdbcTemplateInsert",method = RequestMethod.POST)
    @ResponseBody
    public int jdbcTemplateInsert(@RequestBody User user){
        System.out.println(user.getName()+"/"+user.getPwd()+"/"+user.getPerms()+"/"+user.getAge());
        /*
         * 调用jdbc的方法对数据库修改 新增
         * */
        int update = jdbcTemplate.update("INSERT INTO user VALUES (NULL,?,?,?,?)",user.getName(),user.getPwd(),user.getPerms(),user.getAge());
        return update;
    }

    @RequestMapping(value = "/jdbcTemplateDelete/{id}",method = RequestMethod.DELETE)
    @ResponseBody
    public int jdbcTemplateDelete(@PathVariable("id")Integer id){
        System.out.println(id);
        /*
         * 调用jdbc的方法对数据库修改 删除
         * */
        int update = jdbcTemplate.update("DELETE FROM user WHERE id=?",id);
        return update;
    }

    @RequestMapping(value = "/jdbcTemplateQueryAllDatas1")
    @ResponseBody
    public List<Map<String, Object>> jdbcTemplateQueryAllDatas1(){
        /*
         * 调用jdbc的方法对数据库修改 查询所有数据 方法一
         * */
        String sql = "SELECT * FROM user";
        List<Map<String, Object>> mapList = jdbcTemplate.queryForList(sql);
        return mapList;
    }

    @RequestMapping(value = "/jdbcTemplateQueryAllDatas2")
    @ResponseBody
    public List<User> jdbcTemplateQueryAllDatas2(){
        /*
         * 调用jdbc的方法对数据库修改 查询所有数据 方法二  返回值类型不一样
         * */
        String sql = "SELECT * FROM user";
        List<User> userList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
        return userList;
    }

    /**
     * 例子网址：https://zhuanlan.zhihu.com/p/697358862
     * */
    @RequestMapping(value = "/jdbcTemplateQueryDataById")
    @ResponseBody
    public User jdbcTemplateQueryDataById(@Param("id") Integer id){
        /*
         * 调用jdbc的方法对数据库修改 查询数据
         * */
        String sql = "SELECT * FROM user WHERE id=?";
        User user = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class), id);
        return user;
    }

    @RequestMapping(value = "/jdbcTemplateQueryDataCount")
    @ResponseBody
    public Integer jdbcTemplateQueryDataCount(){
        /*
         * 调用jdbc的方法对数据库修改 查询有多少条数据 返回整数值
         * 根据id查询 SELECT count(id) from user
         * 根据统计总记录数查询 SELECT count(*) from user
         * 从最小开始查 SELECT count(1) from user
         * */
        String sql = "SELECT count(1) from user";
        Integer count = jdbcTemplate.queryForObject(sql, int.class);
        return count;
    }

}



