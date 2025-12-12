package com.example.first_API.controller;

import com.example.first_API.entity.Province;
import com.example.first_API.service.province.ProvinceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/provinces")
@CrossOrigin("*")
public class ProvinceController {

    private final ProvinceService provinceService;

    public ProvinceController(ProvinceService provinceService) {
        this.provinceService = provinceService;
    }

    @PostMapping
    public Province create(@RequestBody Province province) {
        return provinceService.createProvince(province);
    }

    @PutMapping("/{id}")
    public Province update(@PathVariable Long id, @RequestBody Province province) {
        return provinceService.updateProvince(id, province);
    }

    @GetMapping
    public List<Province> getAll() {
        return provinceService.getAllProvinces();
    }

    @GetMapping("/{id}")
    public Province getById(@PathVariable Long id) {
        return provinceService.getProvince(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        provinceService.deleteProvince(id);
        return "Province deleted!";
    }
}

