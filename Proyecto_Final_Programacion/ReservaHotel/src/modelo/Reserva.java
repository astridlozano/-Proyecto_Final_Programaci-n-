/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author astri
 */
public abstract class Reserva implements IExportable, IValidable {
    
    private int codigo;
    private String nombre;
    private String identidad;
    private String telefono;
    private int habitacion;
    private LocalDate entrada;
    private LocalDate salida;
    private boolean clienteFrecuente;
    private boolean earlyCheckIn;
    private boolean desayuno;
    private String atendidoPor;     // quién hizo la reserva (stephanie o astrid)
    private String error = "";

    public Reserva(int codigo, String nombre, String identidad, String telefono, int habitacion,
            LocalDate entrada, LocalDate salida, boolean clienteFrecuente, boolean earlyCheckIn, boolean desayuno,
            String atendidoPor) {
        this.codigo = codigo;
        setNombre(nombre);
        setIdentidad(identidad);
        setTelefono(telefono);
        setHabitacion(habitacion);
        setFechas(entrada, salida);
        this.clienteFrecuente = clienteFrecuente;
        this.earlyCheckIn = earlyCheckIn;
        this.desayuno = desayuno;
        this.atendidoPor = atendidoPor;
    }

    // ----------------- Métodos abstractos -----------------
    // Cada clase hija los hace a su manera (polimorfismo)

    public abstract String getTipo();

    public abstract double getPrecioNoche();

    public abstract double calcularCosto();

    public abstract String generarResumen();

    public abstract int getDatoEspecifico();

    public abstract String getDetalle();

    // ----------------- Métodos  -----------------

    public long getNoches() {
        if (entrada == null || salida == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(entrada, salida);
    }

    // Total: lo que cobra cada clase hija más los extras de los checkbox
    public double calcularTotal() {
        double total = calcularCosto();
        if (earlyCheckIn) {
            total = total + 20;
        }
        if (desayuno) {
            total = total + 12 * getNoches();
        }
        if (clienteFrecuente) {
            total = total - total * 0.10;
        }
        return total;
    }

    // true si la habitación está ocupada esa noche
    public boolean ocupaFecha(LocalDate fecha) {
        return !fecha.isBefore(entrada) && fecha.isBefore(salida);
    }

    // Esta parte del resumen es igual para todas las hijas
    public String resumenGeneral() {
        return "Reserva #" + codigo + " - " + getTipo()
                + "\nHuésped: " + nombre
                + "\nIdentidad: " + identidad
                + "\nTeléfono: " + telefono
                + "\nHabitación: " + habitacion
                + "\nCheck-In: " + entrada + "   Check-Out: " + salida
                + "\nNoches: " + getNoches() + " x $" + getPrecioNoche()
                + "\nAtendido por: " + atendidoPor;
    }

    // Guarda el mensaje de error (solo el primero)
    protected void agregarError(String mensaje) {
        if (error.equals("")) {
            error = mensaje;
        }
    }

    // true si el texto son solo números (si no se puede convertir a número, no lo es)
    private boolean sonNumeros(String texto) {
        try {
            Long.parseLong(texto); // como Integer.parseInt, pero para números largos
            return !texto.startsWith("-");
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // true si el texto tiene algún número (revisa letra por letra)
    private boolean tieneNumeros(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (Character.isDigit(texto.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean esValido() {
        return error.equals("");
    }

    @Override
    public String getError() {
        return error;
    }

    @Override
    public String toCSV() {
        return getTipo() + "," + codigo + "," + nombre + "," + identidad + "," + telefono + ","
                + habitacion + "," + entrada + "," + salida + "," + clienteFrecuente + ","
                + earlyCheckIn + "," + desayuno + "," + getDatoEspecifico() + "," + atendidoPor;
    }

    // ----------------- Getters y setters con validación -----------------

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
            agregarError("El nombre no puede llevar números.");
        } else {
            this.nombre = nombre.replace(",", " "); // sin comas para no dañar el CSV
        }
    }

    public String getIdentidad() {
        return identidad;
    }

    public void setIdentidad(String identidad) {
        identidad = identidad.trim();
        if (identidad.length() != 13 || !sonNumeros(identidad)) {
            agregarError("La identidad debe tener 13 números, sin guiones.");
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
            agregarError("El teléfono debe tener 8 números, sin guiones.");
        } else {
            this.telefono = telefono;
        }
    }

    public int getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(int habitacion) {
        if (habitacion <= 0) {
            agregarError("Seleccione una habitación disponible.");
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
            agregarError("El Check-Out debe ser después del Check-In.");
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

    public void setClienteFrecuente(boolean clienteFrecuente) {
        this.clienteFrecuente = clienteFrecuente;
    }

    public boolean isEarlyCheckIn() {
        return earlyCheckIn;
    }

    public void setEarlyCheckIn(boolean earlyCheckIn) {
        this.earlyCheckIn = earlyCheckIn;
    }

    public boolean isDesayuno() {
        return desayuno;
    }

    public void setDesayuno(boolean desayuno) {
        this.desayuno = desayuno;
    }
}


