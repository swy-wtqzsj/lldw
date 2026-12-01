package com.salmon.pet.utils;

import com.salmon.pet.controller.UploadedImageController;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Base64;

import static org.junit.Assert.*;

public class UploadStorageTest {
    private static final byte[] PNG = Base64.getDecoder().decode(
            "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+/fo8AAAAASUVORK5CYII=");

    @Rule public TemporaryFolder folder = new TemporaryFolder();

    @Before public void useTemporaryUploadDirectory() throws IOException {
        System.setProperty("pet.adoption.upload.dir", folder.newFolder("uploads").getAbsolutePath());
    }

    @After public void resetUploadDirectory() {
        System.clearProperty("pet.adoption.upload.dir");
    }

    @Test public void uploadedImageIsServedFromPersistentDirectory() throws Exception {
        String url = UploadStorage.saveImage(image("cat.png", "image/png", PNG), "lost_");
        assertNotNull(url);
        String name = url.substring(url.lastIndexOf('/') + 1);
        File saved = new File(UploadStorage.directory(), name);
        assertTrue(saved.isFile());
        assertArrayEquals(PNG, Files.readAllBytes(saved.toPath()));

        ResponseEntity<Resource> response = new UploadedImageController().image(name);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("image/png", response.getHeaders().getContentType().toString());
        assertEquals("nosniff", response.getHeaders().getFirst("X-Content-Type-Options"));
    }

    @Test public void invalidContentAndUnsafeNamesAreRejected() throws Exception {
        assertNull(UploadStorage.saveImage(image("fake.png", "image/png", "not an image".getBytes("UTF-8")), ""));
        assertEquals(HttpStatus.NOT_FOUND, new UploadedImageController().image("../secret.png").getStatusCode());
    }

    private static MultipartFile image(final String name, final String type, final byte[] bytes) {
        return new MultipartFile() {
            public String getName() { return "file"; }
            public String getOriginalFilename() { return name; }
            public String getContentType() { return type; }
            public boolean isEmpty() { return bytes.length == 0; }
            public long getSize() { return bytes.length; }
            public byte[] getBytes() { return bytes; }
            public InputStream getInputStream() { return new ByteArrayInputStream(bytes); }
            public void transferTo(File dest) throws IOException { Files.write(dest.toPath(), bytes); }
        };
    }
}
