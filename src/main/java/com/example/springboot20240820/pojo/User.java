package com.example.springboot20240820.pojo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户信息")
public class User {
    @ApiModelProperty("用户id")
    private Integer id;
    @ApiModelProperty("用户名称")
    private String name;
    @ApiModelProperty("用户密码")
    private String pwd;
    @ApiModelProperty("用户说明")
    private String perms;
    @ApiModelProperty("用户年龄")
    private Integer age;
}
