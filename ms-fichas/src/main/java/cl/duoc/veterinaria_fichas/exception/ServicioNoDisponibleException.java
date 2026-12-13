package cl.duoc.veterinaria_fichas.exception;

// Otro microservicio no respondió
public class ServicioNoDisponibleException extends RuntimeException {
  public ServicioNoDisponibleException(String mensaje) {
    super(mensaje);
  }
}
