package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.entity.Design;
import com.interiorhub.interiorhub.repository.DesignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesignService {

    @Autowired
    private DesignRepository designRepo;

    public List<Design> getAll() {
        return designRepo.findAll();
    }

    public Design save(Design design) {
        return designRepo.save(design);
    }

    public List<Design> filter(String bhk, String room) {
        return designRepo.findByBhkTypeAndRoomType(bhk, room);
    }
}