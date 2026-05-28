package com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class FileStorageServiceImpl
        implements FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public String saveFile(
            MultipartFile file) {

        try {

            Path path =
                    Paths.get(uploadDir);

            if(!Files.exists(path)){

                Files.createDirectories(path);
            }

            String originalFileName =
                    file.getOriginalFilename();

            String extension =
                    originalFileName.substring(
                            originalFileName.lastIndexOf(".")
                    );

            String fileName =
                    UUID.randomUUID()
                            + extension;

            Path targetLocation =
                    path.resolve(fileName);

            Files.copy(
                    file.getInputStream(),
                    targetLocation,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return fileName;

        } catch(IOException e){

            throw new RuntimeException(
                    "Upload failed");
        }

    }

    @Override
    public void deleteFile(
            String fileName) {

        try{

            Path filePath =
                    Paths.get(uploadDir)
                            .resolve(fileName);

            Files.deleteIfExists(filePath);

        }catch(IOException e){

            throw new RuntimeException(
                    "Delete file failed");
        }
    }

}
