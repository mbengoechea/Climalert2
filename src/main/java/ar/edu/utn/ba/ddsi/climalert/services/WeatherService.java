package ar.edu.utn.ba.ddsi.climalert.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;

public class WeatherService {
  private RestTemplate restTemplate;
  private RestCondicionClimsticaProperties properties;

  @Value("${base-url}")
  private String apiURL;

  @Value("${base-key}")
  private String apiKey;

  @Value("${base-location}")
  private String ubicacion;


}
