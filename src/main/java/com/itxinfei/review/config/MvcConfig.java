package com.itxinfei.review.config;

import com.itxinfei.review.interceptor.LoginInterceptor;
import com.itxinfei.review.interceptor.RefreshTokenInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.Resource;
import java.nio.file.Paths;

/**
 * 配置拦截器与静态资源映射
 *
 * @author itxinfei（心飞为你飞）
 */
@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    /** 图片上传目录，与 UploadController 使用同一份配置 */
    @Value("${review.upload.image-dir:./uploads/imgs}")
    private String imageUploadDir;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 登录拦截器
        registry.addInterceptor(new LoginInterceptor())
                .excludePathPatterns(
                        "/shop/**",
                        "/voucher/**",
                        "/shop-type/**",
                        "/upload/**",
                        "/imgs/**",
                        "/blog/hot",
                        "/user/code",
                        "/user/login"
                ).order(1);
        // token刷新的拦截器
        registry.addInterceptor(new RefreshTokenInterceptor(stringRedisTemplate)).addPathPatterns("/**").order(0);
    }

    /**
     * 上传的图片直接由应用提供访问，不再依赖本机 nginx 的 html 目录。
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String location = Paths.get(imageUploadDir).toAbsolutePath().normalize().toUri().toString();
        // 目录尚不存在时 toUri() 不会补结尾斜杠，Spring 要求资源位置以 / 结尾，否则解析不到文件
        if (!location.endsWith("/")) {
            location = location + "/";
        }
        registry.addResourceHandler("/imgs/**").addResourceLocations(location);
    }
}