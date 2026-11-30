package com.pprl.companyprofile.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class FileStorageService {

    private static final Logger log = LoggerFactory.getLogger(FileStorageService.class);
    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList(".jpg", ".jpeg", ".png", ".webp");
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5 MB

    private final Path rootUploadPath;

    public FileStorageService(@Value("${pprl.upload.dir:./uploads}") String uploadDir) {
        this.rootUploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.rootUploadPath);
            log.info("File storage initialized at: {}", this.rootUploadPath);
        } catch (IOException e) {
            log.error("Could not create upload root directory at {}", this.rootUploadPath, e);
            throw new RuntimeException("Could not initialize storage directory", e);
        }
    }

    /**
     * Stores an uploaded image in a designated subdirectory (e.g., 'news', 'leadership')
     * and returns the public web URL path (e.g., '/uploads/news/uuid_filename.jpg').
     */
    public String storeFile(MultipartFile file, String subDirectory) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException("Ukuran file melebihi batas maksimal 5 MB.");
        }

        String originalFilename = StringUtils.cleanPath(
                file.getOriginalFilename() != null ? file.getOriginalFilename() : "image.jpg"
        );

        // Security check: Prevent path traversal
        if (originalFilename.contains("..")) {
            throw new IllegalArgumentException("Nama file tidak valid.");
        }

        // Extension check
        String extension = "";
        int dotIndex = originalFilename.lastIndexOf('.');
        if (dotIndex > 0) {
            extension = originalFilename.substring(dotIndex).toLowerCase();
        }

        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException("Format file tidak didukung. Harap gunakan format JPG, JPEG, PNG, atau WEBP.");
        }

        // Create sanitized unique filename
        String baseName = dotIndex > 0 ? originalFilename.substring(0, dotIndex) : originalFilename;
        String sanitizedBaseName = baseName.replaceAll("[^a-zA-Z0-9_-]", "_");
        if (sanitizedBaseName.length() > 30) {
            sanitizedBaseName = sanitizedBaseName.substring(0, 30);
        }
        String uniqueFileName = UUID.randomUUID().toString().substring(0, 8) + "_" + sanitizedBaseName + extension;

        // Resolve target folder
        Path targetDir = this.rootUploadPath.resolve(subDirectory).normalize();
        Files.createDirectories(targetDir);

        Path targetLocation = targetDir.resolve(uniqueFileName);
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        log.info("File successfully saved: {} -> {}", originalFilename, targetLocation);

        // Return web-accessible URL
        return "/uploads/" + subDirectory + "/" + uniqueFileName;
    }

    /**
     * Safely deletes an existing uploaded file from disk if it was stored locally.
     */
    public void deleteFile(String fileUrl) {
        if (fileUrl == null || !fileUrl.startsWith("/uploads/")) {
            return;
        }

        try {
            String relativePath = fileUrl.substring("/uploads/".length());
            Path targetPath = this.rootUploadPath.resolve(relativePath).normalize();

            // Ensure target is inside root upload directory to prevent arbitrary deletion
            if (targetPath.startsWith(this.rootUploadPath) && Files.exists(targetPath)) {
                Files.delete(targetPath);
                log.info("Deleted old file: {}", targetPath);
            }
        } catch (Exception e) {
            log.warn("Could not delete old file {}: {}", fileUrl, e.getMessage());
        }
    }
}
