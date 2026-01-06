package com.reconstruction.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconstruction.backend.model.ImageModel;
import com.reconstruction.backend.repository.ImageRepository;

@Service
public class ImageServiceImpl implements ImageService {

    @Autowired
    private ImageRepository imageRepository;

    @Override
    public ImageModel saveImage(ImageModel image) {
        return imageRepository.save(image);
    }
}
