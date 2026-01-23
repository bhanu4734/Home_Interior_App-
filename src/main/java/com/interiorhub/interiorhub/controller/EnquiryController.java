package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.entity.Enquiry;
import com.interiorhub.interiorhub.service.EnquiryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enquiries")
@CrossOrigin
public class EnquiryController {

    @Autowired
    private EnquiryService enquiryService;

    @PostMapping
    public Enquiry sendEnquiry(@RequestBody Enquiry enquiry) {
        return enquiryService.save(enquiry);
    }

    @GetMapping("/vendor/{vendorId}")
    public List<Enquiry> getVendorEnquiries(@PathVariable Long vendorId) {
        return enquiryService.getByVendor(vendorId);
    }
}