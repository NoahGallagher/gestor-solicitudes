package pe.luis.gestor;

import jakarta.persistence.*;

@Entity
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String descripcion;
    private String estado;

    protected Solicitud() {
    }

    public Solicitud(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = "NUEVA";
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getEstado() { return estado; }
        public void cambiarEstado(String estado) {
        this.estado = estado;
    }

        private String categoria;
    private String prioridad;

    public void clasificar(String categoria, String prioridad) {
        this.categoria = categoria;
        this.prioridad = prioridad;
    }

    public String getCategoria() { return categoria; }
    public String getPrioridad() { return prioridad; }
}