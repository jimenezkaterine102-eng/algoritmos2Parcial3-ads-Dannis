
public class EventoInspeccion {

    private String id;
    private String pozo;
    private String tipoEvento;
    private String descripcion;
    private String fechaHora;

    public EventoInspeccion(String id, String pozo, String tipoEvento,
                           String descripcion, String fechaHora) {
        this.id = id;
        this.pozo = pozo;
        this.tipoEvento = tipoEvento;
        this.descripcion = descripcion;
        this.fechaHora = fechaHora;
    }

    public String getId() {
        return id;
    }

    public String getPozo() {
        return pozo;
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        return "Evento{" +
                "id=" + id +
                ", pozo=" + pozo +
                ", tipo=" + tipoEvento +
                ", descripcion='" + descripcion + '\'' +
                ", fecha=" + fechaHora +
                '}';
    }
}