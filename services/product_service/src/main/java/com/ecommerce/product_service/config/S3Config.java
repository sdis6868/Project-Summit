package com.ecommerce.product_service.config;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "s3")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class S3Config {
    private String endpoint;
    private String accessKey;
    private String secretKey;
    private String bucket;
    private String region;

}
