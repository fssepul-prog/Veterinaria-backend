package cl.duoc.veterinaria_citas.dto;

import java.util.List;

public record ReporteResponse(List<FilaReporte> porServicio, long pacientesNuevos) {}
