package ar.edu.utn.ba.ddsi.climalert.scheduler;

import ar.edu.utn.ba.ddsi.climalert.DTO.CondicionClimaticaDTO;
import ar.edu.utn.ba.ddsi.climalert.DTO.ClimaResponseDTO;
import ar.edu.utn.ba.ddsi.climalert.config.RestClima;
import ar.edu.utn.ba.ddsi.climalert.entities.CondicionClimatica;
import ar.edu.utn.ba.ddsi.climalert.repositories.CondicionClimaticaRepositorio;
import ar.edu.utn.ba.ddsi.climalert.services.ClimaService;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CondicionesScheduler {

  private final ClimaService climaService;
  private final CondicionClimaticaRepositorio climaRepositorio;
  private final RestClima propiedades;

  public CondicionesScheduler(ClimaService climaService, CondicionClimaticaRepositorio climaRepositorio, RestClima propiedades) {
    this.climaService = climaService;
    this.climaRepositorio = climaRepositorio;
    this.propiedades = propiedades;
  }

  @Scheduled(fixedRate = 300000)
  public void obtenerCondiciones(){

    ClimaResponseDTO condicion = climaService.obtenerClimaActual();

    if(condicion != null && condicion.getCurrent() != null) {
      CondicionClimaticaDTO dto = condicion.getCurrent();

      CondicionClimatica nuevaMedicion = new CondicionClimatica(
          dto.getTemperatura(),
          dto.getHumedad(),
          propiedades.getBaseLocation(),
          LocalDate.now(),
          LocalTime.now()
      );

      climaRepositorio.save(nuevaMedicion);
    }

    return;
  }
}
