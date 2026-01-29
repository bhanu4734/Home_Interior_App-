package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.dto.DesignRecommendationRequest;
import com.interiorhub.interiorhub.dto.DesignTemplateDTO;

import java.util.List;

public interface DesignTemplateService {
    List<DesignTemplateDTO> getRecommendations(DesignRecommendationRequest request);
}
