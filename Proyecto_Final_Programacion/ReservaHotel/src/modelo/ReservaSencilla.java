/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author MSI
 */
public class ReservaSencilla extends Reserva {
    
    //Atributos
    private int camasExtra;
    
    public ReservaSencilla(int codigo, String nombre, String identidad, String telefono, 
            int habitacion,LocalDate entrada, LocalDate salida, boolean clienteFrecuente, 
            boolean earlyCheckIn, boolean desayuno, int camasExtra, String atendidoPor){
        super(codigo, nombre, identidad, telefono, habitacion, entrada, salida, clienteFrecuente,
                earlyCheckIn, desayuno, atendidoPor);
        setcamasExtra(camasExtra);
    }
    
    @Override
    public String getTipo(){
        return "Sencilla";
    }
    
    @Override
    public double getPrecioNoche(){
        return 1100;
    }
    
    @Override
    public double calcularCosto(){
        return getNoches() * (getPrecioNoche() + camasExtra * 350);
    }
    
    @Override
    public String generarResumen(){
        return resumenGeneral()
                + "\n" + getDetalle()
                + "\nTotal: L" + calcularTotal();
    }
    
    @Override
    public String getDetalle(){
        return "Camas extra:" + camasExtra;
    }
    
    @Override
    public int getDatoEspecifico(){
        return camasExtra;
    }
    
    public int getcamasExtra(){
        return camasExtra;
    }
    
    public void setcamasExtra(int camasExtra){
        if (camasExtra < 0 || camasExtra > 1) {
            agregarError("Las camas extra deben ser 0 o 1.");
        }
        else {
            this.camasExtra = camasExtra;
        }
    }
      
}
