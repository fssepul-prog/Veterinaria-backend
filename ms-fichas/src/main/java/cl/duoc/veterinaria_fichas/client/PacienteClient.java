package cl.duoc.veterinaria_fichas.client;

import cl.duoc.veterinaria_fichas.exception.*;
import cl.duoc.veterinaria_fichas.model.PacienteRef;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.*;

// Comunicación REST con ms-pacientes; reenvía el JWT del usuario
@Component
public class PacienteClient {
  private final RestClient rest;

  public PacienteClient(@Value("${app.pacientes.url}") String url) {
    this.rest = RestClient.create(url);
  }

  public PacienteRef buscar(Long id, String token) {
    try {
      return rest.get().uri("/api/v1/pacientes/{id}", id)
        .header(HttpHeaders.AUTHORIZATION, token)
        .retrieve().body(PacienteRef.class);
    } catch (HttpClientErrorException.NotFound e) {
      throw new RecursoNoEncontradoException("Paciente no encontrado: " + id);
    } catch (RestClientException e) {
      throw new ServicioNoDisponibleException("No se pudo consultar el paciente, intenta más tarde");
    }
  }
}
