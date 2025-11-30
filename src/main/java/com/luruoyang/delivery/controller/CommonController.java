package com.luruoyang.delivery.controller;

import com.luruoyang.delivery.common.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/**
 * @author luruoyang
 */
@Slf4j
@RestController
@RequestMapping("/common")
@Api(tags = "通用模块")
public class CommonController {

  @Value("${reggie.path}")
  private String basePath;


  @PostMapping("/upload")
  @ApiOperation("文件上传")
  public Result<String> upload(MultipartFile file) {
    String origin = file.getOriginalFilename();
    String suffix = origin.substring(origin.lastIndexOf('.'));


    String filename = UUID.randomUUID() + suffix;

    File dir = new File(basePath);
    if (!dir.exists()) {
      dir.mkdirs();
    }

    try {
      String dest = basePath + filename;
      log.info("file upload path: {}", dest);
      file.transferTo(new File(dest));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return Result.success(filename);
  }

  @GetMapping("/download")
  @ApiOperation("文件下载")
  public void download(String name, HttpServletResponse response) {
    try {
      FileInputStream fis = new FileInputStream(basePath + name);
      BufferedInputStream bis = new BufferedInputStream(fis);

      ServletOutputStream os = response.getOutputStream();

      byte[] bytes = new byte[1024];

      while (true) {
        int read = bis.read(bytes);
        if (read == -1) {
          break;
        }
        os.write(bytes, 0, read);
      }
      os.flush();
      os.close();
      bis.close();

    } catch (Exception e) {

    } finally {

    }
  }
}
