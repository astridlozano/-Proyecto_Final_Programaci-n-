/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/*
 *Esta es la clase padre de todas las reservas.
 * Aqui van los datos wue tienen todas: el huesped, las fechas y los extras.
 * Es abstacta porque nunca se hace una reserva sola, siempre es una Secilla,
 * una Doble o una Suite.
 * 
 * @author astri
 */
public abstract class Reserva implements IExportable, IValidable {
    
    //Atributos
    private int codigo;
    private String nombre;
    private String identidad;
    private String telefono;
    private int habitacion;
    private LocalDate entrada; //dia que llega el huesped
    private LocalDate salida; //dia que se va el huesped
    private boolean clienteFrecuente;
    private boolean earlyCheckIn;
    private boolean desayuno;
    private String atendidoPor;     //quien hizo la reserva (Stephanie o astrid)
    private String error = "";

    //Constructor
    public Reserva(int codigo, String nombre, String identidad, String telefono, int habitacion,
            LocalDate entrada, LocalDate salida, boolean clienteFrecuente, boolean earlyCheckIn, 
            boolean desayuno,String atendidoPor) {
        this.codigo = codigo;       
        //Usamos los set para que cada dato se revise antes de guardarse
        setNombre(nombre);
        setIdentidad(identidad);
        setTelefono(telefono);
        setHabitacion(habitacion);
        setFechas(entrada, salida);        
        this.clienteFrecuente = clienteFrecuente;
        this.earlyCheckIn = earlyCheckIn;
        this.desayuno = desayuno;
        this.atendidoPor = atendidoPor;
    }//Fin de constructor

    //Metodos abstractos
    //Cada clase hija los hace a su manera (polimorfismo)
    public abstract String getTipo();

    public abstract double getPrecioNoche();

    public abstract double calcularCosto();

    public abstract String generarResumen();

    public abstract int getDatoEspecifico();

    public abstract String getDetalle();

    //Metodos
    //Cuenta cuantas noches se queda el huesped
    public long getNoches() {
        if (entrada == null || salida == null) {
            return 0;
        }
        //Cuenta los dias que hay entre la fecha de entrada y de la salida
        return ChronoUnit.DAYS.between(entrada, salida);
    }//Fin de getNoches

    // El total es lo que cobra cada clase hija mas los extras de los checkbox
    public double calcularTotal() {
        double total = calcularCosto();
        if (earlyCheckIn) {
            total = total + 500;
        }
        if (desayuno) {
            total = total + 300 * getNoches();
        }
        if (clienteFrecuente) {
            total = total - total * 0.15; //premio por cada 5 visitas del cliente
        }
        return total;
    }//Fin de calcularTotal

    //True si la habitacion esta ocupada esa noche
    public boolean ocupaFecha(LocalDate fecha) {
        return !fecha.isBefore(entrada) && fecha.isBefore(salida);
    }//Fin de ocupaFecha

    //Esta parte del resumen es igual para todas las hijas
    public String resumenGeneral() {
        return "Reserva #" + codigo + " - " + getTipo()
                + "\nHuesped: " + nombre
                + "\nIdentidad: " + identidad
                + "\nTelefono: " + telefono
                + "\nHabitacion: " + habitacion
                + "\nCheck-In: " + entrada + "   Check-Out: " + salida
                + "\nNoches: " + getNoches() + " x L" + getPrecioNoche()
                + "\nAtendido por: " + atendidoPor;
    }//Fin de resumenGeneral

    //Guarda el mensaje de error (solo el primero)
    protected void agregarError(String mensaje) {
        if (error.equals("")) {
            error = mensaje;
        }
    }//Fin de agregarError

    //Revisa letra por letra que todo sea numero
    private boolean sonNumeros(String texto) {
       for (int i = 0; i < texto.length(); i++){
           if (!Character.isDigit(texto.charAt(i))){
               return false; //encuentra algo que no es un numero
           }
       }
       return true;
    }//Fin de sonNumeros

    //Revisa letra por letra si se colo algun numero
    private boolean tieneNumeros(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (Character.isDigit(texto.charAt(i))) {
                return true;
            }
        }
        return false;
    }//Fin de tieneNumeros

    @Override
    public boolean esValido() {
        return error.equals("");
    }

    @Override
    public String getError() {
        return error;
    }

    //Una reserva en una linea separada por comas para el archivo
    @Override
    public String toCSV() {
        return getTipo() + "," + codigo + "," + nombre + "," + identidad + "," + telefono + ","
                         + habitacion + "," + entrada + "," + salida + "," + clienteFrecuente + ","
                         + earlyCheckIn + "," + desayuno + "," + getDatoEspecifico() + "," + atendidoPor;
    }

    //Getters y Setters
    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        nombre = nombre.trim();
        if (nombre.length() < 3) {
            agregarError("El nombre debe tener al menos 3 letras.");
        } else if (tieneNumeros(nombre)) {
            agregarError("El nombre no puede llevar numeros.");
        } else {
            this.nombre = nombre; // sin comas para no dañar el CSV
        }
    }

    public String getIdentidad() {
        return identidad;
    }

    public void setIdentidad(String identidad) {
        identidad = identidad.trim();
        if (identidad.length() != 13 || !sonNumeros(identidad)) {
            agregarError("La identidad debe tener 13 nuemros, sin guiones.");
        } else {
            this.identidad = identidad;
        }
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        telefono = telefono.trim();
        if (telefono.length() != 8 || !sonNumeros(telefono)) {
            agregarError("El telefono debe tener 8 numeros, sin guiones.");
        } else {
            this.telefono = telefono;
        }
    }

    public int getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(int habitacion) {
        if (habitacion <= 0) {
            agregarError("Seleccione una habitacion disponible.");
        } else {
            this.habitacion = habitacion;
        }
    }

    public LocalDate getEntrada() {
        return entrada;
    }

    public LocalDate getSalida() {
        return salida;
    }

    public void setFechas(LocalDate entrada, LocalDate salida) {
        if (entrada == null || salida == null) {
            agregarError("Seleccione las fechas de Check-In y Check-Out.");
        } else if (!salida.isAfter(entrada)) {
            agregarError("El Check-Out debe ser despues del Check-In.");
        } else if (ChronoUnit.DAYS.between(entrada, salida) > 30) {
            agregarError("Una reserva no puede pasar de 30 noches.");
        } else {
            this.entrada = entrada;
            this.salida = salida;
        }
    }

    public String getAtendidoPor() {
        return atendidoPor;
    }

    public boolean isClienteFrecuente() {
        return clienteFrecuente;
    }

    public boolean isEarlyCheckIn() {
        return earlyCheckIn;
    }

    public boolean isDesayuno() {
        return desayuno;
    }
}//Fin de abstract class Reserva


