package org.example.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{WebConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }


    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        registration.setMultipartConfig(
                // max file size: 10MB for file
                // max request size : // 20MB for request
                // file size threshold : 0 -> start in disk direct
                new MultipartConfigElement(
                        System.getProperty("java.io.tmpdir"),

                        10 * 1024 * 1024,
                        20 * 1024 * 1024,
                        0
                )
        );
    }
}
