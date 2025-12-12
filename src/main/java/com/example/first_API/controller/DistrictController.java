package com.example.first_API.controller;

import com.example.first_API.entity.District;
import com.example.first_API.service.district.DistrictService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/districts")
@CrossOrigin("*")
public class DistrictController {

    private final DistrictService districtService;

    public DistrictController(DistrictService districtService) {
        this.districtService = districtService;
    }

    @PostMapping("/{provinceId}")
    public District create(@PathVariable Long provinceId, @RequestBody District district) {
        return districtService.createDistrict(provinceId, district);
    }

    @PutMapping("/{id}")
    public District update(@PathVariable Long id, @RequestBody District district) {
        return districtService.updateDistrict(id, district);
    }

    @GetMapping("/{id}")
    public District getById(@PathVariable Long id) {
        return districtService.getDistrict(id);
    }

    @GetMapping("/province/{provinceId}")
    public List<District> getByProvince(@PathVariable Long provinceId) {
        return districtService.getDistrictsByProvince(provinceId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        districtService.deleteDistrict(id);
        return "District deleted!";
    }
}
