package com.example.washerservice.configuration;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/washers/**") // Or specify your API endpoint(s)
                .allowedOrigins("http://localhost:3000") //  Replace with your React app's origin
                .allowedMethods("GET", "POST", "PUT", "DELETE") //  Specify allowed HTTP methods
                .allowedHeaders("*"); //  Allow all headers (or specify the ones you need)
    }
}