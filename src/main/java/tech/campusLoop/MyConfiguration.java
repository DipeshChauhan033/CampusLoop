package tech.campusLoop;

import java.nio.file.Paths;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class MyConfiguration {
	
	@Bean
	ModelMapper modelMapper() {
		return new ModelMapper();
	}
	
}


////To display resource image because image is outside the srs/main/resources/sttatic/..
@Configuration 
class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        String uploadPath = Paths.get(System.getProperty("user.dir"),"uploads","resourceListedimg").toUri().toString();
        System.out.println(uploadPath);
        registry.addResourceHandler("/uploadedimages/**").addResourceLocations(uploadPath);
    }
}
