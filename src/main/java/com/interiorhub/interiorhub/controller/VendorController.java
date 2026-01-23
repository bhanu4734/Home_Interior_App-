package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.entity.Vendor;
import com.interiorhub.interiorhub.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendors")
@CrossOrigin
public class VendorController {

    @Autowired
    private VendorService vendorService;

    @PostMapping
    public Vendor addVendor(@RequestBody Vendor vendor) {
        return vendorService.save(vendor);
    }

    @GetMapping
    public List<Vendor> getAllVendors() {
        return vendorService.getAll();
    }

    @GetMapping("/by-city")
    public List<Vendor> getByCity(@RequestParam String city) {
        return vendorService.findByCity(city);
    }
}