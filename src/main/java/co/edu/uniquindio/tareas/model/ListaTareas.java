package co.edu.uniquindio.tareas.model;

import java.util.Date;

public class ListaTareas {
    private String Tareas;
    private Boolean Prioridad;
    private Date fechaInicio;
    private Date fechaPlazo;
    private Boolean estado;

    // Constructor existente (compatibilidad)
    public ListaTareas(String tareas, Boolean prioridad, Date fechaInicio, Date fechaPlazo, Boolean estado) {
        this.Tareas = tareas;
        this.Prioridad = prioridad;
        this.fechaInicio = fechaInicio;
        this.fechaPlazo = fechaPlazo;
        this.estado = estado;
    }

    // ====== Builder ======
    private ListaTareas(Builder b) {
        this.Tareas = b.tareas;
        this.Prioridad = b.prioridad;
        this.fechaInicio = b.fechaInicio;
        this.fechaPlazo = b.fechaPlazo;
        this.estado = b.estado;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String tareas;           // requerido
        private Boolean prioridad=false; // default
        private Date fechaInicio;        // opcional
        private Date fechaPlazo;         // opcional
        private Boolean estado=false;    // default

        public Builder tareas(String v){ this.tareas = v; return this; }
        public Builder prioridad(Boolean v){ this.prioridad = v; return this; }
        public Builder fechaInicio(Date v){ this.fechaInicio = v; return this; }
        public Builder fechaPlazo(Date v){ this.fechaPlazo = v; return this; }
        public Builder estado(Boolean v){ this.estado = v; return this; }

        public ListaTareas build() {
            if (tareas == null || tareas.isBlank())
                throw new IllegalStateException("La descripción (tareas) es obligatoria");
            return new ListaTareas(this);
        }
    }

    // Getters/Setters
    public String getTareas() { return Tareas; }
    public void setTareas(String tareas) { Tareas = tareas; }

    public Boolean getPrioridad() { return Prioridad; }
    public void setPrioridad(Boolean prioridad) { Prioridad = prioridad; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaPlazo() { return fechaPlazo; }
    public void setFechaPlazo(Date fechaPlazo) { this.fechaPlazo = fechaPlazo; }

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "ListaTareas{" +
                "Tareas='" + Tareas + '\'' +
                ", Prioridad=" + Prioridad +
                ", fechaInicio=" + fechaInicio +
                ", fechaPlazo=" + fechaPlazo +
                ", estado=" + estado +
                '}';
    }
}
