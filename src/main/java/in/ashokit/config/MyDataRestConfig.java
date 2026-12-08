package in.ashokit.config;

import in.ashokit.entity.Books;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

// to stop put or delete method
@Configuration
public class MyDataRestConfig implements RepositoryRestConfigurer {

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        HttpMethod[] unsupportedmethods={HttpMethod.DELETE,HttpMethod.PUT};

        config.getExposureConfiguration()
                .forDomainType(Books.class)
                .withItemExposure((metdata, httpMethods) -> httpMethods.disable(unsupportedmethods))
                .withCollectionExposure(((metdata, httpMethods) -> httpMethods.disable(unsupportedmethods)));
    }
}
