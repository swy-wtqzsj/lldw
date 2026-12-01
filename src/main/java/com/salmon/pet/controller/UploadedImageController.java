package com.salmon.pet.controller;

import com.salmon.pet.utils.UploadStorage;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.File;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

@Controller
public class UploadedImageController {
    @GetMapping("/static/uploads/{fileName:.+}")
    public ResponseEntity<Resource> image(@PathVariable("fileName") String fileName) {
        if (!fileName.matches("(?:lost_|appeal_|report_)?[a-f0-9]{32}\\.(jpg|jpeg|png|gif|webp)")) {
            return ResponseEntity.notFound().build();
        }
        File file = new File(UploadStorage.directory(), fileName);
        if (!file.isFile()) {
            return ResponseEntity.notFound().build();
        }
        String ext = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        MediaType type;
        switch (ext) {
            case "png": type = MediaType.IMAGE_PNG; break;
            case "gif": type = MediaType.IMAGE_GIF; break;
            case "webp": type = MediaType.parseMediaType("image/webp"); break;
            default: type = MediaType.IMAGE_JPEG;
        }
        return ResponseEntity.ok()
                .contentType(type)
                .header("X-Content-Type-Options", "nosniff")
                .cacheControl(CacheControl.maxAge(7, TimeUnit.DAYS).cachePublic())
                .body(new FileSystemResource(file));
    }
}
