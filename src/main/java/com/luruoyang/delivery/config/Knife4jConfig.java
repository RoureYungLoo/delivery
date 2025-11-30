//package com.lry.ruijiwaimai.config;
//
//import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
//import com.github.xiaoymin.knife4j.spring.annotations.EnableKnife4j;
//import com.lry.ruijiwaimai.properties.Knife4jProperties;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.MediaType;
//import springfox.documentation.builders.ApiInfoBuilder;
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.service.ApiInfo;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger2.annotations.EnableSwagger2WebMvc;
//
//import javax.activation.MimeType;
//import javax.annotation.Resource;
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.HashSet;
//import java.util.Set;
//
///**
// * @author luruoyang
// */
//@EnableSwagger2WebMvc
//@EnableKnife4j
//@Configuration
//public class Knife4jConfig {
//  @Resource
//  private Knife4jProperties properties;
//
//  @Bean
//  public Docket docket(ApiInfo apiInfo) {
//    Docket docket = new Docket(DocumentationType.SWAGGER_2)
//        .apiInfo(apiInfo)
//        .produces(new HashSet<>(Collections.singletonList(MediaType.APPLICATION_JSON_VALUE)))
//        .groupName("1.0.0")
//        .select()
//        .apis(RequestHandlerSelectors.basePackage("com.lry.ruijiwaimai.controller"))
//        .paths(PathSelectors.any())
//        .build();
//    return docket;
//  }
//
//  @Bean
//  public ApiInfo apiInfo() {
//    ApiInfo apiInfo = new ApiInfoBuilder()
//        .title(properties.getTitle())
//        .version(properties.getVersion())
//        .description(properties.getDescription())
//        .contact(properties.getContact())
//        .license(properties.getLicense())
//        .licenseUrl(properties.getLicenseUrl())
//        .termsOfServiceUrl(properties.getTermsOfServiceUrl())
//        .extensions(properties.getExtensions())
//        .build();
//    return apiInfo;
//  }
//}
