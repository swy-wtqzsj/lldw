package com.salmon.pet.controller;

import com.salmon.pet.utils.UploadStorage;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

/**
 * 管理员与登录用户的图片上传控制器
 */
@Controller
public class UploadController {
    @PostMapping({"/admin/upload", "/user/upload"})
    @ResponseBody
    public Map<String, Object> upload(@RequestParam("file") MultipartFile file, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        if (session.getAttribute("loginUser") == null) {
            result.put("code", 1);
            result.put("msg", "请先登录后上传图片");
            return result;
        }
        if (file == null || file.isEmpty()) {
            result.put("code", 1);
            result.put("msg", "请选择要上传的图片");
            return result;
        }

        try {
            String url = UploadStorage.saveImage(file, "");
            if (url == null) {
                result.put("code", 1);
                result.put("msg", "仅支持 5 MB 以内的有效 JPG、PNG、GIF 或 WebP 图片");
                return result;
            }
            result.put("code", 0);
            result.put("url", url);
            return result;
        } catch (Exception e) {
            result.put("code", 1);
            result.put("msg", "图片保存失败");
            return result;
        }
    }

}
