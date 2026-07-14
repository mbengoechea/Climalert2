package ar.edu.utn.ba.ddsi.climalert.scheduler;

import ar.edu.utn.ba.ddsi.climalert.repositories.CondicionClimaticaRepositorio;
import ar.edu.utn.ba.ddsi.climalert.componentes.Analizador;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AlertaScheduler {

  private final CondicionClimaticaRepositorio climaRepositorio;
  private final Analizador analizador;
  private Long ultimoIdAnalizado;

  public AlertaScheduler(CondicionClimaticaRepositorio climaRepositorio, Analizador analizador) {
    this.climaRepositorio = climaRepositorio;
    this.analizador = analizador;
  }

  @Scheduled(fixedRate = 60000)
  public void analizarCondiciones() {
    climaRepositorio.findLast().ifPresent(ultimaCondicion -> {
      if (ultimoIdAnalizado == null || !ultimoIdAnalizado.equals(ultimaCondicion.getId())) {
        analizador.analizarCondiciones(ultimaCondicion);
        ultimoIdAnalizado = ultimaCondicion.getId();
      }
    });
  }
}
