/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/*
 *Habitacion sencilla, L 1100 la noche.
 *Lo que solo tiene esta es el tipo de cama: personal o matrimonial.
 *La matrimonial sale L 250 mas cada noche.
 * @author MSI
 */
public class ReservaSencilla extends Reserva {
    
    //Atributos
    private int tipoCama; //0 = personla,  1 = matrimonial
    
    //Constructor
    public ReservaSencilla(int codigo, String nombre, String identidad, String telefono, 
                           int habitacion,LocalDate entrada, LocalDate salida, boolean clienteFrecuente, 
                           boolean earlyCheckIn, boolean desayuno, int tipoCama, String atendidoPor){
        super(codigo, nombre, identidad, telefono, habitacion, entrada, salida, clienteFrecuente,
              earlyCheckIn, desayuno, atendidoPor);
        setTipoCama(tipoCama);
    }//Fin del constructor
    
    //Metodos
    @Override
    public String getTipo(){
        return "Sencilla";
    }
    
    @Override
    public double getPrecioNoche(){
        return 1100;
    }
    
    //Si escogio matrimonial le sumo 250 a cada noche
    @Override
    public double calcularCosto(){
        if(tipoCama == 1){
            return getNoches() * (getPrecioNoche() + 250);
        }
        else{
            return getNoches() * getPrecioNoche();
        }
    }
    
    //Resumen de la habitacion sencilla. Lo genral, la cama y el total
    @Override
    public String generarResumen(){
        String resumen = resumenGeneral();
        resumen = resumen + "\n" + getDetalle();
        resumen = resumen + "\nTotal: L" + calcularTotal();
        return resumen;                  
    } 
    
    @Override
    public String getDetalle(){
        if(tipoCama == 1){
            return "Cama: Matrimonial";
        }
        else{
            return "Cama: Personal";
        }
    }
    
    @Override
    public int getDatoEspecifico(){
        return tipoCama;
    }
    
    public int getTipoCama(){
        return tipoCama;
    }
    
    public void setTipoCama(int tipoCama){
        if (tipoCama < 0 || tipoCama > 1) {
            agregarError("Escoja un tipo de cama.");
        }
        else {
            this.tipoCama = tipoCama;
        }
    }
      
}//Fin de class ReservaSencilla
