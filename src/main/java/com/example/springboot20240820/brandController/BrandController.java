package com.example.springboot20240820.brandController;


import com.example.springboot20240820.pojo.Brand;
import com.example.springboot20240820.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 为react brand 创建的接口
 * 跨域问题：
 *
 * */
@RestController
@RequestMapping("/api")
public class BrandController {
    @Autowired
    private BrandService brandService;

    //局部配置（单个接口） 允许所有来源的GET请求. // 或者使用通配符 "*" 允许所有域
//    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/brands")
    public List<Brand> getBrands(){
        return brandService.getBrands();
    }

    @PostMapping("/createBrand")
    public int createBrand(@RequestBody Brand brand){
        return brandService.createBrand(brand);
    }

    @PutMapping("/editbrand")
    public int editBrand(@RequestBody Brand brand){
        return brandService.editBrand(brand);
    }

    @DeleteMapping("/deletebrand/{id}")
    public int deleteBrand(@PathVariable("id") int id){
        return brandService.deleteBrand(id);
    }
}
