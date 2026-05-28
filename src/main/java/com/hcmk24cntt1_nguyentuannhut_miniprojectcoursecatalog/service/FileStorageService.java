package com.hcmk24cntt1_nguyentuannhut_miniprojectcoursecatalog.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    String saveFile(
            MultipartFile file);

    void deleteFile(
            String fileName);

}
