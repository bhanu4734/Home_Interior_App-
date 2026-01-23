package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.VendorImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendorImageRepository extends JpaRepository<VendorImage, Long> {

    List<VendorImage> findByVendorVendorId(Long vendorId);
}
