public class GestorInspecciones {

    private PilaEventos pila;
    private PilaEventos pilaUndo;

    public GestorInspecciones(int capacidad) {
        pila = new PilaEventos(capacidad);
        pilaUndo = new PilaEventos(capacidad);
    }

    public void registrarEvento(EventoInspeccion evento) throws PilaLlenaException {
        pila.push(evento);
        pilaUndo.push(evento); // para undo
    }

    public EventoInspeccion revisarUltimo() throws PilaVaciaException {
        return pila.peek();
    }

    public EventoInspeccion retirarUltimo() throws PilaVaciaException, PilaLlenaException {
        EventoInspeccion evento = pila.pop();
        pilaUndo.push(evento);
        return evento;
    }

    public void deshacerUltimaAccion() throws PilaVaciaException, PilaLlenaException {
        EventoInspeccion evento = pilaUndo.pop();
        pila.push(evento);
    }

    public void listarEventos() {
        pila.mostrarDesdeElTope();
    }

    public int obtenerTamano() {
        return pila.size();
    }
}