package com.xyf.dwglxt.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xyf.dwglxt.domain.ResponseResult;
import com.xyf.dwglxt.domain.entity.Upload;
import com.xyf.dwglxt.mapper.UploadMapper;
import com.xyf.dwglxt.service.FileUploadService;
import com.xyf.dwglxt.utils.FileUploadUtils;
import com.xyf.dwglxt.utils.FileUtils;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Date;

@Slf4j
@Service
public class FileUploadServiceImpl implements FileUploadService {

    @Autowired
    UploadMapper uploadMapper;

    @Override
    public ResponseResult upload(MultipartFile file, String baseDir) throws Exception {
        String originalFilename = file.getOriginalFilename();
        if(originalFilename == null || "".equals(originalFilename)) {
            throw new Exception( "上传文件不能为空");
        }
        //检测是否上传过同样的文件，如果有的话就删除。（这边可根据个人的情况修改逻辑）
        QueryWrapper<Upload> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("xyf_upload_oldName", originalFilename);
        Upload oldEntity = uploadMapper.selectOne(queryWrapper);
        //新的文件
        Upload upload= new Upload();
        upload.setxyf_upload_create_time(new Date());
        upload.setxyf_upload_update_time(new Date());
        upload.setxyf_upload_oldName(file.getOriginalFilename());        //这边可以根据业务修改，项目中不要写死
        upload.setxyf_upload_name("上传模板");
        String fileLocation = null ;
        if(baseDir != null) {
            fileLocation = FileUploadUtils.upload(baseDir, file);
        }else {
            fileLocation = FileUploadUtils.upload(file);
        }

        upload.setxyf_upload_location(fileLocation);
        if(oldEntity != null) {
            //确保新的文件保存成功后，删除原有的同名文件(实体文件 and 数据库文件)
            FileUtils.deleteFile(oldEntity.getxyf_upload_location());
            uploadMapper.deleteById(oldEntity.getxyf_upload_id());
        }
        int res = uploadMapper.insert(upload);
        if (res == 1) {
            return ResponseResult.okResult(upload);
        }else {
            return ResponseResult.errorResult();
        }
    }

    @Override
    public ResponseResult download(HttpServletResponse response, int id) throws IOException {
        QueryWrapper<Upload> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("xyf_upload_id", id);
        Upload upload = uploadMapper.selectOne(queryWrapper);
        response.setHeader("content-type", "application/octet-stream");
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(upload.getxyf_upload_oldName(), "UTF-8"));
        FileUtils.writeBytes(upload.getxyf_upload_location(), response.getOutputStream());
        return ResponseResult.okResult(response);
    }
}
