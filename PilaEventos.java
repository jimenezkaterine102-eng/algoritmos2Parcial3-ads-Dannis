public class PilaEventos {

    private EventoInspeccion[] elementos;
    private int tope;
    private int capacidad;

    public PilaEventos(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new EventoInspeccion[capacidad];
        this.tope = -1;
    }

    /**
     * Inserta un evento en la pila.
     */
    public void push(EventoInspeccion evento) throws PilaLlenaException {
        if (tope == capacidad - 1) {
            throw new PilaLlenaException("La pila está llena");
        }
        elementos[++tope] = evento;
    }

    /**
     * Retira el evento del tope.
     */
    public EventoInspeccion pop() throws PilaVaciaException {
        if (isEmpty()) {
            throw new PilaVaciaException("La pila está vacía");
        }
        return elementos[tope--];
    }

    /**
     * Consulta el tope sin eliminar.
     */
    public EventoInspeccion peek() throws PilaVaciaException {
        if (isEmpty()) {
            throw new PilaVaciaException("La pila está vacía");
        }
        return elementos[tope];
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public int size() {
        return tope + 1;
    }

    public void mostrarDesdeElTope() {
        for (int i = tope; i >= 0; i--) {
            System.out.println(elementos[i]);
        }
    }
}
