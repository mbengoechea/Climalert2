package ar.edu.utn.ba.ddsi.climalert.services.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@JsonIgnoreProperties
@AllArgsConstructor
@NoArgsConstructor
public class CondicionClimaticaActualDTO {

    @JsonProperty("temp_c")
    private double temperatura;

    @JsonProperty("humidity")
    private Integer humedad;
}
