package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.DesignImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DesignImageRepository extends JpaRepository<DesignImage, Long> {

    List<DesignImage> findByDesignDesignId(Long designId);
}
