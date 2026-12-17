package com.ecommerce.sb_ecom.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public String uploadImage(String path, MultipartFile file) throws IOException {
        // 1. Get the filenames of the current or original file
        String originalFilename = file.getOriginalFilename();

        // 2. Generate a unique filename
        String randomId = UUID.randomUUID().toString();
        String filename = randomId.concat(originalFilename.substring(originalFilename.lastIndexOf(".")));
        String filePath = path + File.separator + filename;

        // 3. Check if path exist and create
        File folder = new File(path);
        if (!folder.exists()) {
            folder.mkdir();
        }

        // 4. Upload to server
        Files.copy(file.getInputStream(), Paths.get(filePath));

        // 5. Return filename
        return filename;
    }

}
