/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/*
 *El hotel es el que guarda todas las reservas.
 * Tiene un solo arreglo de tipo Reserva(la clase padre) y ahi van las
 * habitaciones sencillas, dobles, y suites revueltas.
 * 
 * @author astri
 */
public class Hotel implements IExportable {

    //Atributos
    private String nombre;
    private int contador = 0; // cuantas reservas hay guardadas   
    private Reserva[] reservas = new Reserva[30];  // arreglo(maximo 30 reserva para fines de presentar el proyecto.)
    private int[] habitacionesSencillas = {101, 102, 103, 104, 105, 106};
    private int[] habitacionesDobles = {201, 202, 203, 204};
    private int[] habitacionesSuite = {301, 302};

    //Constructor
    //Recibe el nombre del hotel, lo demas ya esta listo arriba
    public Hotel(String nombre) {
        this.nombre = nombre;
    }//Fin de Hotel

    //Getters
    public String getNombre() {
        return nombre;
    }

    public int getContador() {
        return contador;
    }

    // Devuelve la reserva de la posicion i
    public Reserva getReserva(int i) {
        return reservas[i];
    }

    //Metodos para el arreglo  
    //La agrego en el siguiente espacio vacio. Devuelve false si el arreglo ya esta lleno.
    public boolean agregarReserva(Reserva r) {
        if (contador == reservas.length) {
            return false;
        }
        reservas[contador] = r;
        contador++;
        return true;
    }//Fin de agregarReserva

    //Cambio la reserva que esta en esa posicion por la nueva
    public void modificarReserva(int posicion, Reserva r) {
        reservas[posicion] = r;
    }//Fin de modificarReserva

    // Para eliminar, se corren una posicion hacia atras todas las que siguen
    public void eliminarReserva(int posicion) {
        for (int i = posicion; i < contador - 1; i++) {
            reservas[i] = reservas[i + 1];
        }
        contador--;
    }//Fin de eliminarReserva

    //Con el contador en 0 es como si el arreglo estuviera vacio
    public void borrarTodo() {
        contador = 0;
    }//Fin de borrarTodo

    // El codigo nuevo es el mayor que exista + 1
    public int nuevoCodigo() {
        int mayor = 0;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getCodigo() > mayor) {
                mayor = reservas[i].getCodigo();
            }
        }
        return mayor + 1;
    }//Fin de nuevoCodigo

    //Metodos de las habitaciones
    //Devuelvo los numeros de habitacion segun el tipo
    public int[] buscarHabitaciones(String tipo) {
        if (tipo.equals("Doble")) {
            return habitacionesDobles;
        } else if (tipo.equals("Suite")) {
            return habitacionesSuite;
        } else {
            return habitacionesSencillas;
        }
    }//Fin de buscarHabitaciones

    public int contarHabitaciones() {
        return habitacionesSencillas.length + habitacionesDobles.length + habitacionesSuite.length;
    }//Fin de totalHabitaciones

    // Revisa que nadie mas tenga esa habitacion en esas fechas
    // codigoActual es la reserva que estoy modificando, para no chocar con ella misma (0 si es nueva)
    public boolean habitacionLibre(int habitacion, LocalDate entrada, LocalDate salida, int codigoActual) {
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getCodigo() != codigoActual && reservas[i].getHabitacion() == habitacion) {
                // Las fechas se cruzan si una empieza antes de que la otra termine
                if (entrada.isBefore(reservas[i].getSalida()) && reservas[i].getEntrada().isBefore(salida)) {
                    return false;
                }
            }
        }
        return true;
    }//Fin de habitacionLibre

    // Cuantas habitaciones estan ocupadas en una fecha (lo usa el calendario)
    public int habitacionesOcupadas(LocalDate fecha) {
        int ocupadas = 0;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].ocupaFecha(fecha)) {
                ocupadas++;
            }
        }
        return ocupadas;
    }//Finde habitacionesOcupadas

    //Metodos para el cliente frecuente    
    //Cuantas veces ha venido esa persona, la busco por su identidad
    public int contarVisitas(String identidad) {
        int visitas = 0;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getIdentidad().equals(identidad)) {
                visitas++;
            }
        }
        return visitas;
    }//Fin de contarVisitas

    //Cada 5 visitas le toca el descuento (la 5ta, la 10ma, la 15va..)
    //Le sumo 1 porque la reserva que estoy haciendo todavia no esta guardada
    public boolean tocaDescuento(String identidad) {
        int visita = contarVisitas(identidad) + 1;
        if (visita % 5 == 0) {
            return true;
        } else {
            return false;
        }
    }//Fin de tocaDescuento

    //Metodos para el resumen
    public int contarPorTipo(String tipo) {
        int cantidad = 0;
        for (int i = 0; i < contador; i++) {
            if (reservas[i].getTipo().equals(tipo)) {
                cantidad++;
            }
        }
        return cantidad;
    }//Fin de contarPorTipo

    //Cada reserva calcula su total segun su clase, aqui solo los sumamos
    public double calcularIngresos() {
        double total = 0;
        for (int i = 0; i < contador; i++) {
            total = total + reservas[i].calcularTotal(); // cada objeto calcula segun su clase
        }
        return total;
    }//Fin de calcularIngresos

    // Resumen del hotel en una linea separada por comas (metodo de la interfaz IExportable)
    @Override
    public String toCSV() {
        return nombre + "," + contarHabitaciones() + "," + contador + "," + calcularIngresos();
    }

    /*
     * Reservas de prueba (se usan si todavia no existe el archivo reservas.csv)
     * Esto se crea para que el programa no salga vacio la primera vez que se ejecute.
     * Asi al presentar, ya hay datos en la tabla, y un cliente para enseñar la funcion
     * del cliente frecuente.
     */
    public void reservasDePrueba() {
        LocalDate hoy = LocalDate.now();
        agregarReserva(new ReservaDoble(1, "Wendy Meraz", "0102198700388", "98765432", 201,
                hoy, hoy.plusDays(3), false, false, true, 1, "Stephanie Cardona"));
        agregarReserva(new ReservaSuite(2, "Carlos Serrano", "0104198600996", "33445566", 301,
                hoy.plusDays(1), hoy.plusDays(4), false, true, false, 2, "Astrid Lozano"));
        agregarReserva(new ReservaSencilla(3, "Karla Almendarez", "1101198500333", "88776655", 102,
                hoy.plusDays(5), hoy.plusDays(7), false, false, false, 1, "Stephanie Cardona"));
        agregarReserva(new ReservaSencilla(4, "Wendy Meraz", "0102198700388", "98765432", 103,
                hoy.plusDays(10), hoy.plusDays(12), false, false, false, 0, "Astrid Lozano"));
        agregarReserva(new ReservaDoble(5, "Wendy Meraz", "0102198700388", "98765432", 202,
                hoy.plusDays(15), hoy.plusDays(17), false, false, false, 0, "Stephanie Cardona"));
        agregarReserva(new ReservaSencilla(6, "Wendy Meraz", "0102198700388", "98765432", 104,
                hoy.plusDays(20), hoy.plusDays(22), false, false, true, 0, "Astrid Lozano"));
    }//Fin de reservasDePrueba

}//Fin de class Hotel
