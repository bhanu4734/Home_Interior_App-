package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.dto.DesignRecommendationRequest;
import com.interiorhub.interiorhub.dto.DesignTemplateDTO;
import com.interiorhub.interiorhub.service.DesignTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/designs")
@CrossOrigin
public class DesignTemplateController {

    @Autowired
    private DesignTemplateService designTemplateService;

    @GetMapping("/recommendations")
    public List<DesignTemplateDTO> getRecommendations(
            @RequestParam(required = false) String homeType,
            @RequestParam(required = false) String budgetLevel,
            @RequestParam(required = false) String style,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) Integer numberOfRooms) {

        DesignRecommendationRequest request = new DesignRecommendationRequest(
                homeType, budgetLevel, style, priority , numberOfRooms
        );

        return designTemplateService.getRecommendations(request);
    }
}
