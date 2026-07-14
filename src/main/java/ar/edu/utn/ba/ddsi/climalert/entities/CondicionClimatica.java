package ar.edu.utn.ba.ddsi.climalert.entities;

import java.time.LocalDate;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CondicionClimatica {

  private Long id;
  private Double temperatura;
  private Integer humedad;
  private String ubicacion;
  private LocalDate fecha;
  private LocalTime hora;

  public CondicionClimatica(Double temperatura, Integer humedad, String ubicacion, LocalDate fecha, LocalTime hora) {
    this.temperatura = temperatura;
    this.humedad = humedad;
    this.ubicacion = ubicacion;
    this.fecha = fecha;
    this.hora = hora;
  }
}
