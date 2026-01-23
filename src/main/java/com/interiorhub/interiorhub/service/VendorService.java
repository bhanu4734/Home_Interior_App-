package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.entity.Vendor;
import com.interiorhub.interiorhub.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendorService {

    @Autowired
    private VendorRepository vendorRepo;

    public Vendor save(Vendor vendor) {
        return vendorRepo.save(vendor);
    }

    public List<Vendor> getAll() {
        return vendorRepo.findAll();
    }

    public List<Vendor> findByCity(String city) {
        return vendorRepo.findByCity(city);
    }
}