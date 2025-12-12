package com.example.first_API.service.district;

import com.example.first_API.entity.District;

import java.util.List;

public interface DistrictService {
    District createDistrict(Long provinceId, District district);

    District updateDistrict(Long id, District district);

    District getDistrict(Long id);

    List<District> getDistrictsByProvince(Long provinceId);

    void deleteDistrict(Long id);
}
