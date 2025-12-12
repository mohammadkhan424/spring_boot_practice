package com.example.first_API.service.province;

import com.example.first_API.entity.Province;

import java.util.List;

public interface ProvinceService {
    Province createProvince(Province province);

    Province updateProvince(Long id, Province province);

    Province getProvince(Long id);

    List<Province> getAllProvinces();

    void deleteProvince(Long id);
}
