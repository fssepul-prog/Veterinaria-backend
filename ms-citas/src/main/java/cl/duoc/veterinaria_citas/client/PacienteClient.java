package cl.duoc.veterinaria_citas.client;

import cl.duoc.veterinaria_citas.exception.ServicioNoDisponibleException;
import java.time.LocalDate;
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

  public long contarNuevos(LocalDate desde, LocalDate hasta, String token) {
    try {
      return rest.get()
        .uri("/api/v1/pacientes/nuevos?desde={desde}&hasta={hasta}", desde, hasta)
        .header(HttpHeaders.AUTHORIZATION, token)
        .retrieve().body(Long.class);
    } catch (RestClientException e) {
      throw new ServicioNoDisponibleException("No se pudo consultar los pacientes, intenta más tarde");
    }
  }
}
