
public class SolicitanteSubsidio {

    private String nombreCompleto;
    private String cedula;
    private double ingresosMensuales;
    private int cantidadVehiculos;
    private boolean viveEnEcuador;


    public SolicitanteSubsidio(String nombreCompleto, String cedula, double ingresosMensuales,int cantidadVehiculos, boolean viveEnEcuador) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        setIngresosMensuales(ingresosMensuales);
        setCantidadVehiculos(cantidadVehiculos);
        this.viveEnEcuador = viveEnEcuador;
    }


    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public double getIngresosMensuales() {
        return ingresosMensuales;
    }

    public void setIngresosMensuales(double ingresosMensuales) {
        if (ingresosMensuales >= 470) {
            this.ingresosMensuales = ingresosMensuales;
        } else {
            System.out.println("El ingreso mensual no puede ser menor a $470.");
            this.ingresosMensuales = 470;
        }
    }

    public int getCantidadVehiculos() {
        return cantidadVehiculos;
    }

    public void setCantidadVehiculos(int cantidadVehiculos) {
        if (cantidadVehiculos >= 0) {
            this.cantidadVehiculos = cantidadVehiculos;
        } else {
            System.out.println("La cantidad de vehículos no puede ser negativa.");
            this.cantidadVehiculos = 0;
        }
    }

    public boolean isViveEnEcuador() {
        return viveEnEcuador;
    }

    public void setViveEnEcuador(boolean viveEnEcuador) {
        this.viveEnEcuador = viveEnEcuador;
    }

    public boolean subsidioAprobado() {
        return (ingresosMensuales <= 1200 && cantidadVehiculos <= 1 && viveEnEcuador);
    }

    public void generarResultado() {
        System.out.println("\nResultado del subsidio para: " + nombreCompleto);
        if (subsidioAprobado()) {
            System.out.println("Subsidio APROBADO.");
        } else {
            System.out.println("Subsidio RECHAZADO. Motivos:");
            if (ingresosMensuales > 1200)
                System.out.println("- Ingresos mensuales mayores a $1,200.");
            if (cantidadVehiculos > 1)
                System.out.println("- Posee más de un vehículo.");
            if (!viveEnEcuador)
                System.out.println("- No reside en Ecuador.");
        }
    }

    public String toString() {
        return "\nDatos del Solicitante:" +
                "\nNombre: " + nombreCompleto +
                "\nCédula: " + cedula +
                "\nIngresos Mensuales: $" + ingresosMensuales +
                "\nCantidad de Vehículos: " + cantidadVehiculos +
                "\nVive en Ecuador: " + (viveEnEcuador ? "Sí" : "No");
    }

    public static void mostrarReglasSubsidio() {
        System.out.println("\nReglas para obtener el subsidio:");
        System.out.println("- Tener ingresos mensuales menores o iguales a $1,200.");
        System.out.println("- No poseer más de un vehículo registrado.");
        System.out.println("- Tener residencia en Ecuador.");
    }

    public double calcularConsumoMensual() {
        double kmMensuales = 800;
        double consumo = kmMensuales / 40;
        return consumo;
    }

    public double calcularConsumoMensual(double kmExtra) {
        double kmMensuales = 800 + kmExtra;
        double consumo = kmMensuales / 40;
        return consumo;
    }
}
