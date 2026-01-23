package com.interiorhub.interiorhub.service;

import org.apache.commons.io.FilenameUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class ImageService {

    private final String uploadDir = "src/main/resources/static/uploads/";

    public String upload(MultipartFile file) {
        try {
            String ext = FilenameUtils.getExtension(file.getOriginalFilename());
            String fileName = UUID.randomUUID() + "." + ext;
            File saveFile = new File(uploadDir + fileName);
            file.transferTo(saveFile);
            return "/uploads/" + fileName;
        } catch (IOException e) {
            throw new RuntimeException("Image upload failed");
        }
    }
}