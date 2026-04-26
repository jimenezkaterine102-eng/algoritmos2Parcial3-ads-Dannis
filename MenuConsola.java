import java.util.Scanner;

public class MenuConsola {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestorInspecciones gestor = new GestorInspecciones(100);
        int opcion;

        do {
            System.out.println("\n--- PETROSTACK ---");
            System.out.println("1. Registrar evento");
            System.out.println("2. Ver último evento");
            System.out.println("3. Retirar evento");
            System.out.println("4. Deshacer acción");
            System.out.println("5. Listar eventos");
            System.out.println("6. Tamaño");
            System.out.println("7. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {

                    case 1:
                        System.out.print("Código pozo: ");
                        String codigo = sc.nextLine();

                        System.out.print("Municipio: ");
                        String municipio = sc.nextLine();

                        System.out.print("Tipo (FUGA, MANTENIMIENTO, LECTURA_PRESION, CIERRE_TURNO): ");
                        String tipo = sc.nextLine();

                        System.out.print("Descripción: ");
                        String desc = sc.nextLine();

                        System.out.print("Hora: ");
                        String hora = sc.nextLine();


                        EventoInspeccion evento = new EventoInspeccion(
                                codigo,
                                municipio,
                                tipo,
                                desc,
                                hora
                        );

                        gestor.registrarEvento(evento);
                        break;

                    case 2:
                        System.out.println(gestor.revisarUltimo());
                        break;

                    case 3:
                        System.out.println("Retirado: " + gestor.retirarUltimo());
                        break;

                    case 4:
                        gestor.deshacerUltimaAccion();
                        System.out.println("Acción deshecha");
                        break;

                    case 5:
                        gestor.listarEventos();
                        break;

                    case 6:
                        System.out.println("Tamaño: " + gestor.obtenerTamano());
                        break;

                    case 7:
                        System.out.println("Cierre del sistema PetroStack");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 7);

        sc.close();
    }
}