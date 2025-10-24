package com.ruoyi.web.controller.system;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.web.core.config.MinioService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final MinioService minioService;

    public FileController(MinioService minioService) {
        this.minioService = minioService;
    }

    @PostMapping("/upload")
    public AjaxResult uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            String fileName = file.getOriginalFilename();
            minioService.uploadFile(fileName, file.getInputStream());
            String fileUrl = String.format("%s/%s/%s", minioService.getBaseUrl(), minioService.getBucketName(), fileName);
            return AjaxResult.success(fileUrl);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }
}
