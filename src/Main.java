
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SolicitanteSubsidio.mostrarReglasSubsidio();

        System.out.println("\nRegistro de Solicitante");
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();

        System.out.print("Cédula: ");
        String cedula = sc.nextLine();

        System.out.print("Ingresos mensuales ($): ");
        double ingresos = sc.nextDouble();

        System.out.print("Cantidad de vehículos: ");
        int vehiculos = sc.nextInt();

        System.out.print("¿Vive en Ecuador? (true/false): ");
        boolean vive = sc.nextBoolean();

        SolicitanteSubsidio s = new SolicitanteSubsidio(nombre, cedula, ingresos, vehiculos, vive);

        System.out.println(s.toString());
        s.generarResultado();

        // Calcular consumo mensual
        System.out.println("\n--- Cálculo de Consumo ---");
        double consumoBase = s.calcularConsumoMensual();
        System.out.println("Consumo mensual estimado (sin km extra): " + consumoBase + " galones");

        System.out.print("Ingrese kilómetros adicionales recorridos: ");
        double extra = sc.nextDouble();

        double consumoExtra = s.calcularConsumoMensual(extra);
        System.out.println("Consumo mensual con km extra: " + consumoExtra + " galones");

        sc.close();
    }
}
