package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path rootLocation = Paths.get("uploads");

    public FileStorageService() {
        // Tạo thư mục uploads nếu chưa tồn tại
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Không thể khởi tạo thư mục lưu trữ!");
        }
    }

    public String storeFile(MultipartFile file) {
        try {
            // 1. Kiểm tra rỗng
            if (file.isEmpty()) {
                throw new RuntimeException("Không được để trống file.");
            }

            // 2. Kiểm tra định dạng ảnh (Validate Content-Type)
            // Chỉ chấp nhận: image/png, image/jpeg
            String contentType = file.getContentType();
            if(contentType == null || !contentType.startsWith("image/")) {
                throw new RuntimeException("Chỉ chấp nhận file ảnh (JPG, PNG).");
            }

            // 3. Đổi tên file an toàn (UUID)
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFileName = UUID.randomUUID().toString() + extension;

            // 4. Lưu file
            Path destinationFile = this.rootLocation.resolve(
                            Paths.get(newFileName))
                    .normalize().toAbsolutePath();

            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, destinationFile, StandardCopyOption.REPLACE_EXISTING);
            }

            return newFileName;

        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi lưu file.", e);
        }
    }
}