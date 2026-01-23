package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendorRepository extends JpaRepository<Vendor, Long> {

    List<Vendor> findByCity(String city);

    List<Vendor> findByCategory(String category);
}
