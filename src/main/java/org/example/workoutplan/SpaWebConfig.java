package org.example.workoutplan;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

@Configuration
public class SpaWebConfig implements WebMvcConfigurer {

    Logger logger = Logger.getLogger(SpaWebConfig.class.getName());

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/")
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {
                    @Override
                    protected Resource getResource(String resourcePath, Resource location) throws IOException {
                        Resource requestedResource = location.createRelative(resourcePath);
                        if (requestedResource.exists() && requestedResource.isReadable()) {
                            SpaWebConfig.this.logger.log(Level.CONFIG, "SPA branch 1");
                            return requestedResource;
                        }
                        if (resourcePath.startsWith("api/") || resourcePath.equals("api")) {
                            SpaWebConfig.this.logger.log(Level.CONFIG, "SPA branch 2");
                            return null;
                        }
                        ClassPathResource classPathResource = new ClassPathResource("/static/index.html");
                        SpaWebConfig.this.logger.log(Level.CONFIG, classPathResource.getPath());
                        return classPathResource;
                    }
                });
    }
}
