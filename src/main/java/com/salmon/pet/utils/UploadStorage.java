package com.salmon.pet.utils;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/** Stores uploaded images outside the deployed WAR so redeploys do not erase them. */
public final class UploadStorage {
    private static final List<String> ALLOWED_EXT = Arrays.asList("jpg", "jpeg", "png", "gif", "webp");
    private UploadStorage() { }

    public static File directory() {
        String property = System.getProperty("pet.adoption.upload.dir");
        if (property != null && !property.trim().isEmpty()) {
            return new File(property.trim()).getAbsoluteFile();
        }
        String configured = System.getenv("PET_ADOPTION_UPLOAD_DIR");
        if (configured != null && !configured.trim().isEmpty()) {
            return new File(configured.trim()).getAbsoluteFile();
        }
        return new File(System.getProperty("user.home"), "pet-adoption/uploads");
    }

    /** Returns a public relative URL, or null when the file is not an allowed image. */
    public static String saveImage(MultipartFile file, String prefix) throws IOException {
        if (file == null || file.isEmpty() || file.getSize() > 5L * 1024 * 1024) return null;
        if (!Arrays.asList("", "lost_", "appeal_", "report_").contains(prefix)) {
            throw new IllegalArgumentException("Invalid image prefix");
        }
        String original = file.getOriginalFilename();
        if (original == null || !original.contains(".")) return null;
        String ext = original.substring(original.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        if (!ALLOWED_EXT.contains(ext)) return null;
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/") || !hasImageSignature(file, ext)) return null;

        File dir = directory();
        if (!dir.isDirectory() && !dir.mkdirs()) throw new IOException("Cannot create upload directory");
        String fileName = prefix + UUID.randomUUID().toString().replace("-", "") + "." + ext;
        file.transferTo(new File(dir, fileName));
        return "/static/uploads/" + fileName;
    }

    private static boolean hasImageSignature(MultipartFile file, String ext) throws IOException {
        byte[] header = new byte[12];
        int length = 0;
        try (InputStream input = file.getInputStream()) {
            while (length < header.length) {
                int read = input.read(header, length, header.length - length);
                if (read <= 0) break;
                length += read;
            }
        }
        if (length < header.length) return false;
        if ("jpg".equals(ext) || "jpeg".equals(ext)) {
            return (header[0] & 0xff) == 0xff && (header[1] & 0xff) == 0xd8 && (header[2] & 0xff) == 0xff;
        }
        if ("png".equals(ext)) {
            return (header[0] & 0xff) == 0x89 && header[1] == 'P' && header[2] == 'N' && header[3] == 'G';
        }
        if ("gif".equals(ext)) {
            return header[0] == 'G' && header[1] == 'I' && header[2] == 'F' && header[3] == '8';
        }
        return header[0] == 'R' && header[1] == 'I' && header[2] == 'F' && header[3] == 'F'
                && header[8] == 'W' && header[9] == 'E' && header[10] == 'B' && header[11] == 'P';
    }
}
