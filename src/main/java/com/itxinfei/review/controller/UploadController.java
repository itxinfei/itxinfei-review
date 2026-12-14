package com.itxinfei.review.controller;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.itxinfei.review.dto.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 *
 */
@Slf4j
@RestController
@RequestMapping("upload")
public class UploadController {

    /**
     * 图片上传根目录，由 review.upload.image-dir 配置（默认 ./uploads/imgs），
     * 不再写死本机绝对路径；与 MvcConfig 的 /imgs/** 静态映射指向同一目录。
     */
    @Value("${review.upload.image-dir:./uploads/imgs}")
    private String imageUploadDir;

    @PostMapping("blog")
    public Result uploadImage(@RequestParam("file") MultipartFile image) {
        try {
            // 获取原始文件名称
            String originalFilename = image.getOriginalFilename();
            // 生成新文件名
            String fileName = createNewFileName(originalFilename);
            // 保存文件（父目录不存在时先建）
            File target = new File(imageUploadDir, fileName);
            FileUtil.mkParentDirs(target);
            // 必须传绝对路径：MultipartFile#transferTo 对相对路径会写到容器临时目录
            image.transferTo(target.getAbsoluteFile());
            // 返回结果
            log.debug("文件上传成功，{}", fileName);
            return Result.ok(fileName);
        } catch (IOException e) {
            throw new RuntimeException("文件上传失败", e);
        }
    }

    @GetMapping("/blog/delete")
    public Result deleteBlogImg(@RequestParam("name") String filename) {
        // 只允许删除上传目录内的文件：name 来自请求参数，必须挡住 ../ 与绝对路径
        Path root = Paths.get(imageUploadDir).toAbsolutePath().normalize();
        String relative = filename.replace('\\', '/');
        if (relative.startsWith("/")) {
            relative = relative.substring(1);
        }
        Path target = root.resolve(relative).normalize();
        if (relative.isEmpty() || !target.startsWith(root) || Files.isDirectory(target)) {
            return Result.fail("错误的文件名称");
        }
        FileUtil.del(target.toFile());
        return Result.ok();
    }

    private String createNewFileName(String originalFilename) {
        // 获取后缀
        String suffix = StrUtil.subAfter(originalFilename, ".", true);
        // 生成目录
        String name = UUID.randomUUID().toString();
        int hash = name.hashCode();
        int d1 = hash & 0xF;
        int d2 = (hash >> 4) & 0xF;
        // 判断目录是否存在
        File dir = new File(imageUploadDir, StrUtil.format("/blogs/{}/{}", d1, d2));
        if (!dir.exists()) {
            dir.mkdirs();
        }
        // 生成文件名
        return StrUtil.format("/blogs/{}/{}/{}.{}", d1, d2, name, suffix);
    }
}
