
package org.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import java.nio.file.Paths;

@Configuration
@ComponentScan("org.example.web")
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        WebMvcConfigurer.super.addInterceptors(registry);
    }
    // Controllers
//
//    @Bean
//    public AnimeListController animeListController() {
//        return new AnimeListController();
//    }
//
//    @Bean
//    public AboutUsController aboutUsController() {
//        return new AboutUsController();
//    }


    // Static Resource Handler

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/css/**")
                .addResourceLocations("/css/");

        registry.addResourceHandler("/images/**")
                .addResourceLocations("/images/");


        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(
                        Paths.get("uploads")
                                .toAbsolutePath()
                                .normalize()
                                .toUri()
                                .toString()
                );
    }

    // View Resolver
    @Bean
    public ViewResolver viewResolver() {
        return new InternalResourceViewResolver(
                "/WEB-INF/views/",
                ".jsp"
        );
    }


    // Resolver 3shan upload el images..
    @Bean
    public MultipartResolver multipartResolver() {
        return new StandardServletMultipartResolver();
    }
}
