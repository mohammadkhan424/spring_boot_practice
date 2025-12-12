package com.example.first_API.service.district;

import com.example.first_API.entity.District;
import com.example.first_API.entity.Province;
import com.example.first_API.repository.DistrictRepository;
import com.example.first_API.repository.ProvinceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DistrictServiceImpl implements DistrictService{
    private final DistrictRepository districtRepository;
    private final ProvinceRepository provinceRepository;

    public DistrictServiceImpl(DistrictRepository districtRepository, ProvinceRepository provinceRepository) {
        this.districtRepository = districtRepository;
        this.provinceRepository = provinceRepository;
    }

    @Override
    public District createDistrict(Long provinceId, District district) {

        Province province = provinceRepository.findById(provinceId)
                .orElseThrow(() -> new RuntimeException("Province not found"));

        district.setProvince(province);

        return districtRepository.save(district);
    }

    @Override
    public District updateDistrict(Long id, District district) {
        District existing = districtRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("District not found"));

        existing.setName(district.getName());
        return districtRepository.save(existing);
    }

    @Override
    public District getDistrict(Long id) {
        return districtRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("District not found"));
    }

    @Override
    public List<District> getDistrictsByProvince(Long provinceId) {
        return districtRepository.findAll().stream()
                .filter(d -> d.getProvince().getId().equals(provinceId))
                .toList();
    }

    @Override
    public void deleteDistrict(Long id) {
        districtRepository.deleteById(id);
    }
}
