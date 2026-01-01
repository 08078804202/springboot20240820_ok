package com.example.springboot20240820.dao;


import com.example.springboot20240820.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface BookMapper {

    @Select("select * from user where id=#{id}")
    public User selectBookByID(Integer id);
}
