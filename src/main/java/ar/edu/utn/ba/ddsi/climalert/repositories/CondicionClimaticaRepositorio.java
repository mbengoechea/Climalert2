package ar.edu.utn.ba.ddsi.climalert.repositories;

import ar.edu.utn.ba.ddsi.climalert.utils.GeneradorIdSecuencial;
import ar.edu.utn.ba.ddsi.climalert.entities.CondicionClimatica;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class CondicionClimaticaRepositorio {

  private final List<CondicionClimatica> historicoClima = new ArrayList<>();
  private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

  public CondicionClimatica save(CondicionClimatica condicion) {
    if(condicion.getId() == null) {
      condicion.setId(generadorId.siguiente());
      historicoClima.add(condicion);
      return condicion;
    }
    delete(condicion);
    historicoClima.add(condicion);
    return condicion;
  }

  public Optional<CondicionClimatica> findById(Long id) {
    return historicoClima.stream()
        .filter(c -> c.getId().equals(id))
        .findFirst();
  }

  public List<CondicionClimatica> findAll() {
    return new ArrayList<>(historicoClima);
  }

  public void delete(CondicionClimatica condicion) {
    if (condicion.getId() == null) {
      return;
    }
    historicoClima.removeIf(c -> c.getId().equals(condicion.getId()));
  }

  public Optional<CondicionClimatica> findLast() {
    if (historicoClima.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(historicoClima.get(historicoClima.size() - 1));
  }
}

