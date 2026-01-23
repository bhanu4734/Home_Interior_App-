package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.entity.Design;
import com.interiorhub.interiorhub.service.DesignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/designs")
@CrossOrigin
public class DesignController {

    @Autowired
    private DesignService designService;

    @GetMapping
    public List<Design> getAllDesigns() {
        return designService.getAll();
    }

    @PostMapping
    public Design addDesign(@RequestBody Design design) {
        return designService.save(design);
    }

    @GetMapping("/filter")
    public List<Design> filterDesigns(
            @RequestParam String bhk,
            @RequestParam String room) {
        return designService.filter(bhk, room);
    }
}
