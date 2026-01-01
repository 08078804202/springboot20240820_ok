package com.example.springboot20240820.dao;

import com.example.springboot20240820.pojo.Brand;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Mapper
public interface BrandDao {
    public List<Brand> getBrands();
    public int createBrand(Brand brand);
    public int editBrand(Brand brand);
    public int deleteBrand(int id);
}
