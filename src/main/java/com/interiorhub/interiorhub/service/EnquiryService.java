package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.entity.Enquiry;
import com.interiorhub.interiorhub.repository.EnquiryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnquiryService {

    @Autowired
    private EnquiryRepository enquiryRepo;

    public Enquiry save(Enquiry enquiry) {
        enquiry.setStatus("NEW");
        return enquiryRepo.save(enquiry);
    }

    public List<Enquiry> getByVendor(Long vendorId) {
        return enquiryRepo.findByVendorVendorId(vendorId);
    }
}