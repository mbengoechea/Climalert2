package ar.edu.utn.ba.ddsi.climalert.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "rest-clima")
@Data
public class RestClima {

  private String baseUrl;

  private String baseKey;

  private String baseLocation;
}
