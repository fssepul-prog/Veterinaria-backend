package cl.duoc.veterinaria_catalogo.exception;

// Otro microservicio no respondió
public class ServicioNoDisponibleException extends RuntimeException {
  public ServicioNoDisponibleException(String mensaje) {
    super(mensaje);
  }
}
