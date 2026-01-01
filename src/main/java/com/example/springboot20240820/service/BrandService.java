package com.example.springboot20240820.service;

import com.example.springboot20240820.pojo.Brand;

import java.util.List;

public interface BrandService {
    public List<Brand> getBrands();
    public int createBrand(Brand brand);
    public int editBrand(Brand brand);
    public int deleteBrand(int id);
}
