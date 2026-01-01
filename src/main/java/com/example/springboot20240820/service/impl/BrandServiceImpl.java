package com.example.springboot20240820.service.impl;

import com.example.springboot20240820.dao.BrandDao;
import com.example.springboot20240820.pojo.Brand;
import com.example.springboot20240820.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandServiceImpl implements BrandService {
    @Autowired
    private BrandDao brandDao;
    @Override
    public List<Brand> getBrands() {
        return brandDao.getBrands();
    }

    @Override
    public int createBrand(Brand brand) {
        return brandDao.createBrand(brand);
    }

    @Override
    public int editBrand(Brand brand) {
        return brandDao.editBrand(brand);
    }

    @Override
    public int deleteBrand(int id) {
        return brandDao.deleteBrand(id);
    }
}
