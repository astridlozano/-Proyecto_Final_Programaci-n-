/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/*
 *
 * @author astri
 * Aqui se guardan todas las reservas en un solo arreglo de tipo Reserva(la clase padre).
 * En ese arreglo se mezclan objetos ReservaSencilla, ReservaDoble y ReservaSuite.
 * Tambien implementa IExportable, asi la interfaz no es solo de las reservas.
 */
public class Hotel implements IExportable {
    
    private Reserva[] reservas = new Reserva[100];  // arreglo polimorfico (maximo 100 reservas)
    private int contador = 0;                       // cuantas reservas hay guardadas
    private int[] habitacionesSencillas = {101, 102, 103, 104, 105, 106};
    private int[] habitacionesDobles = {201, 202, 203, 204};
    private int[] habitacionesSuite = {301, 302};

    public Hotel() {
    }

    // Reservas de prueba (se usan si todavia no existe el archivo reservas.csv)
    public void cargarEjemplos() {
        LocalDate hoy = LocalDate.now();
        agregar(new ReservaDoble(1, "Percy Crews", "0801199011111", "98765432", 201,
                hoy, hoy.plusDays(3), false, false, true, 2, "Stephanie Cardona"));
        agregar(new ReservaSuite(2, "Maria Lopez", "0501198522222", "33445566", 301,
                hoy.plusDays(1), hoy.plusDays(4), true, true, false, 2, "Astrid Lozano"));
        agregar(new ReservaSencilla(3, "Jose Martinez", "1101199533333", "88776655", 102,
                hoy.plusDays(5), hoy.plusDays(7), false, false, false, 1, "Stephanie Cardona"));
    }

    // Cuantas reservas hay
    public int getCantidad() {
        return contador;
    }

    // Devuelve la reserva de la posicion i
    public Reserva getReserva(int i) {
        return reservas[i];
    }

    // Crea la clase hija que toca segun el tipo (el radio button decide el tipo)
    public Reserva crearReserva(String tipo, int codigo, String nombre, String identidad, String telefono,
            int habitacion, LocalDate entrada, LocalDate salida, boolean frecuente, boolean early,
            boolean desayuno, int dato, String atendidoPor) {
        if (tipo.equals("Doble")) {
            return new ReservaDoble(codigo, nombre, identidad, telefono, habitacion, entrada, salida, frecuente, early, desayuno, dato, atendidoPor);
        } else if (tipo.equals("Suite")) {
            return new ReservaSuite(codigo, nombre, identidad, telefono, habitacion, entrada, salida, frecuente, early, desayuno, dato, atendidoPor);
        } else {
            return new ReservaSencilla(codigo, nombre, identidad, telefono, habitacion, entrada, salida, frecuente, early, desayuno, dato, atendidoPor);
        }
    }

    // Agrega al final. Devuelve false si el arreglo ya esta lleno
    public boolean agregar(Reserva r) {
        if (contador == reservas.length) {
            return false;
        }
        reservas[contador] = r;
        contador++;
        return true;
    }

    public void modificar(int posicion, Reserva r) {
        reservas[posicion] = r;
    }

    // Para eliminar, se corren una posicion hacia atras todas las que siguen
    public void eliminar(int posicion) {
        for (int i = posicion; i < contador - 1; i++) {
            reservas[i] = reservas[i + 1];
        }
        contador--;
    }

    // Con el contador en 0 el arreglo queda "vacio" (lo que habia se va sobrescribiendo)
    public void borrarTodo() {
        contador = 0;
    }

    // El codigo nuevo es el mayor que exista + 1
    public int siguienteCodigo() {
        int mayor = 0;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getCodigo() > mayor) {
                mayor = reservas[i].getCodigo();
            }
        }
        return mayor + 1;
    }

    public int[] habitacionesDe(String tipo) {
        if (tipo.equals("Doble")) {
            return habitacionesDobles;
        } else if (tipo.equals("Suite")) {
            return habitacionesSuite;
        } else {
            return habitacionesSencillas;
        }
    }

    public int totalHabitaciones() {
        return habitacionesSencillas.length + habitacionesDobles.length + habitacionesSuite.length;
    }

    // Revisa que ninguna otra reserva tenga esa habitacion en esas fechas
    // codigoIgnorar: la reserva que se esta modificando (0 si es nueva)
    public boolean habitacionLibre(int habitacion, LocalDate entrada, LocalDate salida, int codigoIgnorar) {
        for (int i = 0; i < contador; i++) {
            Reserva r = reservas[i];
            if (r.getCodigo() != codigoIgnorar && r.getHabitacion() == habitacion) {
                // Las fechas se cruzan si una empieza antes de que la otra termine
                if (entrada.isBefore(r.getSalida()) && r.getEntrada().isBefore(salida)) {
                    return false;
                }
            }
        }
        return true;
    }

    public int contarPorTipo(String tipo) {
        int cantidad = 0;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getTipo().equals(tipo)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public double calcularIngresos() {
        double total = 0;
        for (int i = 0; i < contador; i++) {
            total = total + reservas[i].calcularTotal(); // cada objeto calcula segun su clase
        }
        return total;
    }

    // Cuantas habitaciones estan ocupadas en una fecha (lo usa el calendario)
    public int contarOcupadas(LocalDate fecha) {
        int cantidad = 0;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].ocupaFecha(fecha)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    // Resumen del hotel en una linea separada por comas (metodo de la interfaz IExportable)
    @Override
    public String toCSV() {
        return "Hotel Brisas del Caribe," + totalHabitaciones() + "," + contador + "," + calcularIngresos();
        
    }
}
 
  
    

