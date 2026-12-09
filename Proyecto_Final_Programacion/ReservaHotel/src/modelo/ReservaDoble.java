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
public class ReservaDoble extends Reserva{
    
    //Atributos
    private int kids;
    
    public ReservaDoble(int codigo, String nombre, String identidad, String telefono, 
            int habitacion,LocalDate entrada, LocalDate salida, boolean clienteFrecuente, 
            boolean earlyCheckIn, boolean desayuno, int kids, String atendidoPor){
        super(codigo, nombre, identidad, telefono, habitacion, entrada, salida, clienteFrecuente,
                earlyCheckIn, desayuno, atendidoPor);
        setKids(kids);
    }
    
    @Override
    public String getTipo(){
        return "Doble";
    }
    
    @Override
    public double getPrecioNoche(){
        return 1900;
    }
    
    @Override
    public double calcularCosto(){
        return getNoches() * (getPrecioNoche() + kids * 250);
    }
    
    @Override
    public String generarResumen(){
        return resumenGeneral()
                + "\n" + getDetalle()
                + "\nTotal: L" + calcularTotal();
    }
    
    @Override
    public String getDetalle(){
        return "Niños:" + kids; //probar si se ve bien!!
    }
    
    @Override
    public int getDatoEspecifico(){
        return kids;
    }
    
    public int getKids(){
        return kids;
    }
    
    public void setKids(int kids){
        if (kids < 0 || kids > 4){
            agregarError("La cantidad de niños debe estar entre 0 y 4.");
        }
        else {
            this.kids = kids;
        }
    }
    
}
