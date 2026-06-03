package com.xyf.dwglxt.controller;


import com.xyf.dwglxt.domain.Dto.Add.AddClassDto;
import com.xyf.dwglxt.domain.ResponseResult;
import org.apache.commons.compress.compressors.xz.XZCompressorInputStream;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;


@RestController
@RequestMapping("/josn")
public class DataController {

    @PostMapping("/get")
    public String list(@RequestBody int[] data) {
        System.out.println(data.toString());
//        int[] data = {253, 55, 122, 88, 90, 0, 0, 4, 230, 214, 180, 70, 2, 0, 33, 1, 22, 0, 0, 0, 116, 47, 229, 163, 224, 2, 175, 1, 11, 93, 0,
//                61, 136, 137, 198, 84, 54, 195, 23, 79, 228, 225, 112, 134, 29, 231, 4, 36, 149, 80, 146, 217, 208, 43, 118, 53, 102, 105, 193, 187, 28, 198, 7, 181, 39, 122, 160, 156, 110, 179, 115, 153, 140, 77, 247, 121, 134, 154, 243, 129, 153, 45, 2, 48, 100, 205, 176, 239, 89, 214, 28, 207, 50, 8, 47, 211, 93, 67, 133, 221, 183, 21, 234, 80, 133, 230, 21, 84, 70, 130, 111, 248, 18, 182, 77, 240, 18, 216, 18, 79, 70, 29, 118, 36, 0, 185, 152, 75, 192, 11, 84, 246, 215, 188, 244, 80, 200, 235, 187, 5, 115, 137, 177, 205, 239, 127, 155, 123, 53, 57, 127, 235, 153, 214, 6, 63, 68, 142, 189, 47, 23, 7, 136, 70, 170, 188, 240, 195, 221, 235, 123, 206, 152, 58, 108, 134, 98, 146, 79, 136, 124, 124, 145, 49, 222, 108, 122, 4, 182, 41, 5, 151, 72, 177, 193, 194, 115, 103, 236, 209, 253, 99, 51, 46, 108, 111, 69, 40, 184, 109, 74, 7, 172, 225, 215, 86, 93, 152, 170, 19, 208, 134, 19, 24, 74, 36, 91, 236, 124, 10, 191, 24, 127, 82, 107, 227, 50, 20, 242, 67, 232, 218, 110, 190, 140, 192, 114, 12, 84, 94, 160, 163, 202, 62, 203, 25, 59, 236, 162, 22, 61, 18, 226, 184, 236, 84, 35, 120, 111, 68, 192, 69, 52, 102, 18, 129, 221, 110, 35, 178, 100, 50, 116, 202, 211, 62, 49, 100, 37, 37, 193, 52, 63, 14, 227, 220, 35, 104, 0, 0, 165, 130, 147, 57, 164, 123, 164, 228, 0, 1, 167, 2, 176, 5, 0, 0, 154, 42, 53, 166, 177, 196, 103, 251, 2, 0, 0, 0, 0, 4, 89, 90};
        JSONObject jsonPayload = null;
        try {
            // 1. 将int数组转换为byte数组
            byte[] byteData = new byte[data.length];
            for (int i = 0; i < data.length; i++) {
                byteData[i] = (byte) data[i];
            }

            // 2. 解压XZ数据
            byte[] decompressedData = decompressXZ(byteData);

            // 3. 将解压后的字节转换为字符串
            String jsonString = new String(decompressedData, StandardCharsets.UTF_8);

            // 4. 解析JSON
             jsonPayload = new JSONObject(jsonString);

            // 5. 打印JSON结果
            System.out.println("解压成功，JSON内容:");
            System.out.println(jsonPayload.toString(4)); // 使用4空格缩进格式化输出
        } catch (Exception e) {
            System.err.println("解压或解析失败: " + e.getMessage());
            e.printStackTrace();
        }
        return jsonPayload.toString(4);

    }
    private static byte[] decompressXZ(byte[] compressedData) throws IOException {
        try (ByteArrayInputStream byteIn = new ByteArrayInputStream(compressedData);
             XZCompressorInputStream xzIn = new XZCompressorInputStream(byteIn);
             ByteArrayOutputStream byteOut = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = xzIn.read(buffer)) != -1) {
                byteOut.write(buffer, 0, bytesRead);
            }
            return byteOut.toByteArray();
        }
    }

}
