package com.xyf.dwglxt.service;

import com.xyf.dwglxt.domain.ResponseResult;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileUploadService {

    ResponseResult upload(MultipartFile file, String baseDir) throws Exception;

    ResponseResult download(HttpServletResponse response , int id) throws IOException;

}