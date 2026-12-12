/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/*
 *Habitacion Suite, L 2900 la noche.
 *Lo que solo tiene esta habitacion es que el cliente escoje un servicio:
 *ninguno, spa(L 1200) o jacuzzi (L 800). Se cobra una sola vez.
 *
 * @author MSI
 */
public class ReservaSuite extends Reserva {

    //Atributos
    private int servicio; //0 =  ninguno, 1 = spa, 2 = jacuzzi

    //Constructor
    public ReservaSuite(int codigo, String nombre, String identidad, String telefono, int habitacion,
            LocalDate entrada, LocalDate salida, boolean clienteFrecuente, boolean earlyCheckIn,
            boolean desayuno, int servicio, String atendidoPor) {
        super(codigo, nombre, identidad, telefono, habitacion, entrada, salida, clienteFrecuente, earlyCheckIn, desayuno, atendidoPor);
        setServicio(servicio);
    }//Fin de COnstructor

    //Metodos
    @Override
    public String getTipo() {
        return "Suite";
    }

    @Override
    public double getPrecioNoche() {
        return 2900;
    }

    //Cuanto cuesta el servicio que escogio
    public double getPrecioServicio() {
        if (servicio == 1) {
            return 1200;
        } else if (servicio == 2) {
            return 800;
        } else {
            return 0;
        }
    }//Fin de getPrecioServicio

    //Las noches por el precio y aparte el servicio
    @Override
    public double calcularCosto() {
        return getNoches() * getPrecioNoche() + getPrecioServicio();
    }

    @Override
    public String generarResumen() {
        String resumen = resumenGeneral();
        resumen = resumen + "\n" + getDetalle();
        resumen = resumen + "\nTotal: L" + calcularTotal();
        return resumen;
    }

    @Override
    public String getDetalle() {
        if (servicio == 1) {
            return "Servicio: Spa";
        } else if (servicio == 2) {
            return "Servicio: Jacuzzi";
        } else {
            return "Servicio: Ninguno";
        }
    }

    @Override
    public int getDatoEspecifico() {
        return servicio;
    }

    public int getServicio() {
        return servicio;
    }

    //Solo hay tres opciones, de 0 a 2
    public void setServicio(int servicio) {
        if (servicio < 0 || servicio > 2) {
            agregarError("Escoja un servicio para la suite.");
        } else {
            this.servicio = servicio;
        }
    }

}//Fin de class ReservaSuite
