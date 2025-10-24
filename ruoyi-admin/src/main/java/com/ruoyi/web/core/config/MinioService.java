package com.ruoyi.web.core.config;

import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
public class MinioService {

    private final MinioClient minioClient;

    @Value("${minio.bucket.name}")
    private String bucketName;

    @Value("${minio.url}")
    private String minioUrl;

    public MinioService(@Value("${minio.url}") String url,
                        @Value("${minio.access-key}") String accessKey,
                        @Value("${minio.secret-key}") String secretKey) {
        this.minioClient = MinioClient.builder()
                .endpoint(url)
                .credentials(accessKey, secretKey)
                .build();
        this.minioUrl = url;
    }

    public void uploadFile(String fileName, InputStream stream) throws Exception {
        try {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(fileName)
                            .stream(stream, stream.available(), -1)
                            .build()
            );
        } finally {
            stream.close(); // 确保关闭输入流
        }
    }

    public String getBaseUrl() {
        return minioUrl; // 直接返回构造时的 URL
    }

    public String getBucketName() {
        return bucketName;
    }

}
