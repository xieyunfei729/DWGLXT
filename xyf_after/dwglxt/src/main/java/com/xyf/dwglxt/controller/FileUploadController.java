package com.xyf.dwglxt.controller;

import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.service.FileUploadService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class FileUploadController {

    @Autowired
    FileUploadService fileUploadService;

    @PostMapping("/upload")
    public ResponseResult upload(MultipartFile file) throws Exception {
        ResponseResult upload = fileUploadService.upload(file, null);
        return upload;
    }

    @PostMapping("/upload/template")
    public ResponseResult uploadPlace(MultipartFile file) throws Exception {
        ResponseResult upload = fileUploadService.upload(file, "H:\\upload");
        return upload;
    }

    @PostMapping("/download/{id}")
    public ResponseResult downloadFile(HttpServletResponse response,@PathVariable int id) throws IOException {
        ResponseResult download = fileUploadService.download(response, id);
        return download;
    }
}
