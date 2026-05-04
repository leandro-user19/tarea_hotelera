import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Codigo: ");
        String codigo = sc.nextLine();

        System.out.println("Tipo habitacion: ");
        String tipoHabitacion = sc.nextLine();

        System.out.println("Numero de noches: ");
        int numeroNoches = sc.nextInt();

        System.out.println("Disponible (true/false): ");
        boolean disponible = sc.nextBoolean();
        sc.nextLine();

        System.out.println("Nombre cliente: ");
        String nombre = sc.nextLine();

        System.out.println("Cedula: ");
        String cedula = sc.nextLine();

        System.out.println("Desayuno incluido (true/false): ");
        boolean desayunoIncluido = sc.nextBoolean();

        System.out.println("Costo servicio basico: ");
        double costoServicioBasico = sc.nextDouble();

        System.out.println("Servicio adicional (true/false): ");
        boolean servicio = sc.nextBoolean();

        System.out.println("Recargo: ");
        double recargo = sc.nextDouble();

        System.out.println("Jacuzzi (true/false): ");
        boolean jacuzzi = sc.nextBoolean();

        System.out.println("Servicio premium (true/false): ");
        boolean servicioPremium = sc.nextBoolean();

        System.out.println("Numero de personas: ");
        int numeroPersonas = sc.nextInt();

        Habitacion hab = new HabitacionFamiliar(
                codigo, tipoHabitacion, 100, numeroNoches, disponible,
                nombre, cedula, desayunoIncluido, costoServicioBasico,
                servicio, recargo, jacuzzi, servicioPremium,
                numeroPersonas
        );

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Subtotal: " + hab.hospedajeBasesubtotal());
        System.out.println("Descuento: " + hab.descuento());
        System.out.println("Total: " + hab.calcularHospedaje());
        System.out.println(hab);

    }
}
