package ar.edu.utn.ba.ddsi.climalert.services;

import ar.edu.utn.ba.ddsi.climalert.config.RestClima;
import ar.edu.utn.ba.ddsi.climalert.DTO.ClimaResponseDTO;
import java.net.URI;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class ClimaService {

  private RestTemplate restTemplate;
  private RestClima propiedades;

  public ClimaService(RestTemplate template, RestClima propiedades){

    this.restTemplate = template;
    this.propiedades = propiedades;
  }

  public ClimaResponseDTO obtenerClimaActual() {

    try {
      URI uri = UriComponentsBuilder
          .fromUriString(propiedades.getBaseUrl())
          .queryParam("key", propiedades.getBaseKey())
          .queryParam("q", propiedades.getBaseLocation())
          .build()
          .toUri();

      return restTemplate.getForObject(uri, ClimaResponseDTO.class);
    } catch (Exception e) {
      System.err.println("Error al consumir WeatherAPI: " + e.getMessage());
      return null;
    }
  }
}
