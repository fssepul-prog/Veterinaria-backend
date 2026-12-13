package cl.duoc.veterinaria_pacientes.exception;

public class ConflictoException extends RuntimeException {
  public ConflictoException(String mensaje) {
    super(mensaje);
  }
}
