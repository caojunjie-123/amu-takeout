package com.amu.amutakeout.Controller;

import com.amu.amutakeout.pojo.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/admin/files")
public class FileController {

    @Value("${sky.upload.path}")
    private String uploadPath;

    @Value("${sky.upload.access-url-prefix}")
    private String accessUrlPrefix;

    @PostMapping
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return Result.error("上传文件不能为空");
        }

        Path directory = Paths.get(uploadPath);
        Files.createDirectories(directory);

        String originalFilename = file.getOriginalFilename();
        String extension = "";
        if (originalFilename != null) {
            int dotIndex = originalFilename.lastIndexOf('.');
            if (dotIndex >= 0) {
                extension = originalFilename.substring(dotIndex);
            }
        }

        String filename = UUID.randomUUID() + extension;
        file.transferTo(directory.resolve(filename));
        return Result.success(accessUrlPrefix + filename);
    }
}
