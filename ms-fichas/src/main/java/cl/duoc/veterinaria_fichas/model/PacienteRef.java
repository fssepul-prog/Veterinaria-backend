package cl.duoc.veterinaria_fichas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter @Setter
public class PacienteRef {
  @Column(name = "paciente_id", nullable = false)
  private Long id;

  @Column(name = "paciente_nombre")
  private String nombre;

  @Column(name = "paciente_especie")
  private String especie;

  @Column(name = "paciente_nombre_dueno")
  private String nombreDueno;

  @Column(name = "paciente_correo_dueno")
  private String correoDueno;
}
