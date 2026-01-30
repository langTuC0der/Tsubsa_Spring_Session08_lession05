package com.example.demo.controller;


import com.example.demo.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    @Autowired
    private FileStorageService storageService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("image") MultipartFile file) {
        // Gọi service để lưu file
        // Nếu có lỗi (File rỗng, Sai định dạng...), Service sẽ throw RuntimeException
        // Và GlobalExceptionHandler sẽ tự động bắt lấy.

        String generatedFileName = storageService.storeFile(file);

        return ResponseEntity.ok("Upload thành công. Tên file mới: " + generatedFileName);
    }
}
