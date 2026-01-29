package com.interiorhub.interiorhub.service.impl;

import com.interiorhub.interiorhub.dto.DesignRecommendationRequest;
import com.interiorhub.interiorhub.dto.DesignTemplateDTO;
import com.interiorhub.interiorhub.entity.DesignAsset;
import com.interiorhub.interiorhub.entity.DesignTemplate;
import com.interiorhub.interiorhub.entity.DesignTemplateAsset;
import com.interiorhub.interiorhub.repository.DesignTemplateAssetRepository;
import com.interiorhub.interiorhub.repository.DesignTemplateRepository;
import com.interiorhub.interiorhub.service.DesignTemplateService;
import com.interiorhub.interiorhub.specification.DesignTemplateSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DesignTemplateServiceImpl implements DesignTemplateService {

    @Autowired
    private DesignTemplateRepository designTemplateRepository;

    @Autowired
    private DesignTemplateAssetRepository designTemplateAssetRepository;

    @Override
    public List<DesignTemplateDTO> getRecommendations(DesignRecommendationRequest request) {
        Specification<DesignTemplate> spec = Specification.where(DesignTemplateSpecification.isActive())
                .and(DesignTemplateSpecification.hasHomeType(request.getHomeType()))
                .and(DesignTemplateSpecification.hasBudgetLevel(request.getBudgetLevel()))
                .and(DesignTemplateSpecification.hasStyle(request.getStyle()))
                .and(DesignTemplateSpecification.hasPriority(request.getPriority()));

        List<DesignTemplate> templates = designTemplateRepository.findAll(spec);

        return templates.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private DesignTemplateDTO convertToDTO(DesignTemplate template) {
        List<DesignTemplateAsset> assets = designTemplateAssetRepository.findByDesignTemplateId(template.getId());
        List<String> imageUrls = assets.stream()
                .map(dta -> dta.getDesignAsset().getAssetUrl())
                .collect(Collectors.toList());

        return DesignTemplateDTO.builder()
                .designId(template.getId())
                .name(template.getName())
                .description(template.getDescription())
                .homeType(template.getHomeType())
                .budgetLevel(template.getBudgetLevel())
                .style(template.getStyle())
                .priority(template.getPriority())
                .imageUrls(imageUrls)
                .build();
    }
}
