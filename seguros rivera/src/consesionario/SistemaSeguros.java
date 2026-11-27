
package consesionario;

import java.util.Scanner;

import java.util.Scanner;

public class SistemaSeguros {

    Scanner teclado;
    Persona duenoActual;
    Unidad unidadActual;
    Poliza polizaActual;
    int contadorPoliza;

    public SistemaSeguros() {
        System.out.println("Bienvenido a Seguros Riviera");

        this.teclado = new Scanner(System.in);
        this.duenoActual = new Persona();
        this.unidadActual = new Taxi();
        this.unidadActual = new Combi();
        this.polizaActual = new Poliza();
        this.contadorPoliza = 1001;

        this.menu();
    }

    public void menu() {
        int opcion = -1;

        do {
            System.out.println(" OPCIONES DE REGISTRO "
                    + "\n0. Salir"
                    + "\n1. Registrar dueno"
                    + "\n2. Registrar unidad"
                    + "\n3. Generar poliza"
                    + "\n4. Mostrar informacion de poliza activa"
                    + "\nSelecciona una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 0 -> {
                    System.out.println("Saliendo del sistema...");
                    System.exit(0);
                }

                case 1 -> {
                    System.out.println(" REGISTRO DE DUENO");
                    System.out.print("Nombre del dueno: ");
                    String nombre = teclado.nextLine();
                    System.out.print("RFC: ");
                    String rfc = teclado.nextLine();
                    System.out.print("Telefono: ");
                    String telefono = teclado.nextLine();

                    duenoActual = new Persona(nombre, rfc, telefono);
                    System.out.println("!Dueno registrado exitosamente!");
                }

                case 2 -> {
                    System.out.println(" REGISTRO DE UNIDAD ");
                    System.out.print("Placa: ");
                    String placa = teclado.nextLine();
                    System.out.print("Marca: ");
                    String marca = teclado.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = teclado.nextLine();

                    System.out.println("Tipo de unidad: 1.Taxi  2.Combi  3.Autobus  4.Camioneta");
                    int tipo = teclado.nextInt();
                    teclado.nextLine(); 

                    if (tipo == 1) {
                        System.out.print("Ruta: ");
                        String ruta = teclado.nextLine();
                        System.out.print("Numero de Sitio: ");
                        String sitio = teclado.nextLine();
                        System.out.print("Numero de pasajeros: ");
                        int pas = teclado.nextInt();
                        teclado.nextLine();
                        unidadActual = new Taxi(placa, marca, modelo, ruta, sitio, pas);
                    } else if (tipo == 2) {
                        System.out.print("Ruta: ");
                        String ruta = teclado.nextLine();
                        System.out.print("Numero de Sitio: ");
                        String sitio = teclado.nextLine();
                        System.out.print("Numero de pasajeros: ");
                        int pas = teclado.nextInt();
                        teclado.nextLine();
                        unidadActual = new Combi(placa, marca, modelo, ruta, sitio, pas);
                    } else if (tipo == 3) {
                        System.out.print("Ruta: ");
                        String ruta = teclado.nextLine();
                        System.out.print("Numero de Sitio: ");
                        String sitio = teclado.nextLine();
                        System.out.print("Numero de pasajeros: ");
                        int pas = teclado.nextInt();
                        teclado.nextLine();
                        unidadActual = new Autobus(placa, marca, modelo, ruta, sitio, pas);
                    } else if (tipo == 4) {
                        System.out.print("Capacidad de carga (kg): ");
                        double carga = teclado.nextDouble();
                        unidadActual = new Camioneta(placa, marca, modelo, carga);
                    } else {
                        System.out.println("Tipo no va1ido.");
                        break;
                    }
                    System.out.println("!Unidad registrada exitosamente!");
                }

                case 3 -> {
                    System.out.println("GENERAR POLIZA ");
                    System.out.print("Vigencia (Mensual, Trimestral, Semestral, Anual): ");
                    String vigencia = teclado.nextLine();

                    System.out.print("Cobertura (Amplia / Danos a terceros): ");
                    String cobertura = teclado.nextLine();

                    System.out.print("Monto total de la poliza: $");
                    double monto = teclado.nextDouble();
                    teclado.nextLine(); 
                    polizaActual = new Poliza(contadorPoliza++, vigencia, cobertura, monto, duenoActual, unidadActual);
                    System.out.println("!Poliza generada con exito!");
                }

                case 4 -> {
                    System.out.println(" POLIZA ACTIVA ");
                    polizaActual.mostrarPoliza();
                }

                default ->
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    public static void main(String[] args) {
        new SistemaSeguros();
    }
}
