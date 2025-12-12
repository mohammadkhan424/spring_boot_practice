package com.example.first_API.service.province;

import com.example.first_API.entity.Province;
import com.example.first_API.repository.ProvinceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProvinceServiceImpl implements ProvinceService{
    private final ProvinceRepository provinceRepository;

    public ProvinceServiceImpl(ProvinceRepository provinceRepository) {
        this.provinceRepository = provinceRepository;
    }

    @Override
    public Province createProvince(Province province) {
        return provinceRepository.save(province);
    }

    @Override
    public Province updateProvince(Long id, Province province) {
        Province existing = provinceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Province not found"));

        existing.setName(province.getName());
        return provinceRepository.save(existing);
    }

    @Override
    public Province getProvince(Long id) {
        return provinceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Province not found"));
    }

    @Override
    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }

    @Override
    public void deleteProvince(Long id) {
        provinceRepository.deleteById(id);
    }
}
