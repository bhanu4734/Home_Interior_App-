package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.Design;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DesignRepository extends JpaRepository<Design, Long> {

    List<Design> findByBhkTypeAndRoomType(String bhkType, String roomType);

    List<Design> findByStyle(String style);
}