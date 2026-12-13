package cl.duoc.veterinaria_citas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

// Nombre y precio quedan guardados como eran al pedir la hora
@Embeddable
@Getter @Setter
public class ServicioRef {
  @Column(name = "servicio_id", nullable = false)
  private Long id;

  @Column(name = "servicio_nombre")
  private String nombre;

  @Column(name = "servicio_precio")
  private Integer precio;
}
