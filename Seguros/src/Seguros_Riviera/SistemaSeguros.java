
package Seguros_Riviera;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaSeguros {
    private static ArrayList<Persona> listaPersonas = new ArrayList<>();
    private static ArrayList<Unidad> listaUnidades = new ArrayList<>();
    private static ArrayList<Poliza> listaPolizas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n--- SEGUROS RIVIERA - MENU PRINCIPAL ---");
            System.out.println("1. Registrar Dueno");
            System.out.println("2. Registrar Unidad");
            System.out.println("3. Generar Poliza");
            System.out.println("4. Mostrar Polizas Activas");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1: registrarPersona(); break;
                case 2: registrarUnidad(); break;
                case 3: generarPoliza(); break;
                case 4: mostrarPolizas(); break;
                case 5: System.out.println("¡Gracias por utilizar el sistema!"); break;
                default: System.out.println("Opcion no válida.");
            }
        } while (opcion != 5);
    }

    private static void registrarPersona() {
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("RFC: ");
        String rfc = scanner.nextLine();
        System.out.print("Telefono: ");
        String tel = scanner.nextLine();

        listaPersonas.add(new Persona(nombre, rfc, tel));
        System.out.println("-> Propietario registrado exitosamente.");
    }

    private static void registrarUnidad() {
        System.out.println("Seleccione tipo de unidad:");
        System.out.println("1. Taxi | 2. Combi | 3. Autobus | 4. Camioneta");
        int tipo = Integer.parseInt(scanner.nextLine());

        System.out.print("Placa: ");
        String placa = scanner.nextLine();
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        Unidad nuevaUnidad = null;
        switch (tipo) {
            case 1:
                System.out.print("Numero de Licencia de Taxi: ");
                int lic = Integer.parseInt(scanner.nextLine());
                nuevaUnidad = new Taxi(placa, marca, modelo, lic);
                break;
            case 2:
                System.out.print("Ruta asignada: ");
                String ruta = scanner.nextLine();
                nuevaUnidad = new Combi(placa, marca, modelo, ruta);
                break;
            case 3:
                System.out.print("Capacidad de pasajeros: ");
                int cap = Integer.parseInt(scanner.nextLine());
                nuevaUnidad = new Autobus(placa, marca, modelo, cap);
                break;
            case 4:
                System.out.print("Capacidad de carga: ");
                double carga = Double.parseDouble(scanner.nextLine());
                nuevaUnidad = new Camioneta(placa, marca, modelo, carga);
                break;
            default:
                System.out.println("Tipo no valido.");
                return;
        }

        listaUnidades.add(nuevaUnidad);
        System.out.println("-> Unidad registrada exitosamente.");
    }

    private static void generarPoliza() {
        if (listaPersonas.isEmpty() || listaUnidades.isEmpty()) {
            System.out.println("Error: Debe registrar al menos una persona y una unidad primero.");
            return;
        }

        System.out.print("Numero de Poliza: ");
        String num = scanner.nextLine();
        System.out.print("Vigencia(Mensual, Trimestral, Semestral, Anual): ");
        String vigencia = scanner.nextLine();
        System.out.print("Tipo Cobertura (Amplia / golpes a terceros): ");
        String cobertura = scanner.nextLine();
        System.out.print("Monto ($): ");
        double monto = Double.parseDouble(scanner.nextLine());

        System.out.println("\nSeleccione el numero del propietario:");
        for (int i = 0; i < listaPersonas.size(); i++) {
            System.out.println(i + ". " + listaPersonas.get(i).getNombre());
        }
        int indexPersona = Integer.parseInt(scanner.nextLine());

        System.out.println("\nSeleccione el numero de la unidad:");
        for (int i = 0; i < listaUnidades.size(); i++) {
            System.out.println(i + ". " + listaUnidades.get(i).getTipo() + " [" + listaUnidades.get(i).getPlaca() + "]");
        }
        int indexUnidad = Integer.parseInt(scanner.nextLine());

        Poliza poliza = new Poliza(num, vigencia, cobertura, monto, listaUnidades.get(indexUnidad), listaPersonas.get(indexPersona));
        listaPolizas.add(poliza);
        System.out.println("-> Poliza generada correctamente.");
    }

    private static void mostrarPolizas() {
        if (listaPolizas.isEmpty()) {
            System.out.println("No hay polizas activas registradas.");
            return;
        }
        for (Poliza p : listaPolizas) {
            p.mostrarPoliza();
        }
    }
}