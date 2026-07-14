package ar.edu.utn.ba.ddsi.climalert.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ClimaResponseDTO {

  @JsonProperty("current")
  private CondicionClimaticaDTO current;
}
