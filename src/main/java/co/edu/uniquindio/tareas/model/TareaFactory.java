package co.edu.uniquindio.tareas.model;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class TareaFactory {

    public enum TipoTarea { URGENTE, NORMAL, LARGOPLAZO }

    public static ListaTareas crear(TipoTarea tipo, String descripcion) {
        switch (tipo) {
            case URGENTE:
                return ListaTareas.builder()
                        .tareas(descripcion)
                        .prioridad(true)
                        .fechaInicio(hoy())
                        .fechaPlazo(hoy()) // vence hoy
                        .estado(false)
                        .build();
            case LARGOPLAZO:
                return ListaTareas.builder()
                        .tareas(descripcion)
                        .prioridad(false)
                        .fechaInicio(hoy())
                        .fechaPlazo(enDias(14))
                        .estado(false)
                        .build();
            case NORMAL:
            default:
                return ListaTareas.builder()
                        .tareas(descripcion)
                        .prioridad(false)
                        .estado(false)
                        .build();
        }
    }

    // Overload práctico: por fechas en ISO (yyyy-MM-dd)
    public static ListaTareas crearPersonalizada(String desc, boolean prioridad, String inicioISO, String plazoISO, boolean estado) {
        return ListaTareas.builder()
                .tareas(desc)
                .prioridad(prioridad)
                .fechaInicio(parse(inicioISO))
                .fechaPlazo(parse(plazoISO))
                .estado(estado)
                .build();
    }

    // Helpers
    private static Date hoy() {
        return Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
    private static Date enDias(int d) {
        return Date.from(LocalDate.now().plusDays(d).atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
    private static Date parse(String iso) {
        if (iso == null || iso.isBlank()) return null;
        LocalDate ld = LocalDate.parse(iso);
        return Date.from(ld.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}