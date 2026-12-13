package cl.duoc.veterinaria_citas.client;

import cl.duoc.veterinaria_citas.exception.*;
import cl.duoc.veterinaria_citas.model.ServicioRef;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.*;

// Comunicación REST con ms-catalogo
@Component
public class ServicioClient {
  private final RestClient rest;

  public ServicioClient(@Value("${app.catalogo.url}") String url) {
    this.rest = RestClient.create(url);
  }

  public ServicioRef buscar(Long id) {
    try {
      return rest.get().uri("/api/v1/servicios/{id}", id).retrieve().body(ServicioRef.class);
    } catch (HttpClientErrorException.NotFound e) {
      throw new RecursoNoEncontradoException("Servicio no encontrado: " + id);
    } catch (RestClientException e) {
      throw new ServicioNoDisponibleException("No se pudo consultar el servicio, intenta más tarde");
    }
  }
}
