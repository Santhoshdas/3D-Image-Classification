package com.reconstruction.backend.controller;

import java.io.File;
import java.io.FileInputStream;

import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@CrossOrigin
public class ImageController {

    @PostMapping("/upload")
    public ResponseEntity<String> upload(
            @RequestParam("files") MultipartFile[] files) {

        try {
            if (files == null || files.length == 0) {
                return ResponseEntity.badRequest().body("No files uploaded");
            }

            String uploadPath =
                "D:/DESKTOP FILES/Projects/3dImageReconstruction/uploads";

            File dir = new File(uploadPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            for (MultipartFile file : files) {
                if (file.isEmpty()) continue;

                File saved =
                    new File(dir, file.getOriginalFilename());
                file.transferTo(saved);
            }

            return ResponseEntity.ok("Processing images... Please wait.");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/result")
    public ResponseEntity<Resource> getModel() throws Exception {

        File file =
            new File("D:/DESKTOP FILES/Projects/3dImageReconstruction/outputs/model.obj");

        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        InputStreamResource resource =
            new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=model.obj")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}
