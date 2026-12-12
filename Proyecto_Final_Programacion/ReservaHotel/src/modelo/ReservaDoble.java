/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/*
 *Habitacion doble, L 1900 la noche.
 * Lo que solo tiene esta clase es el servicio de lavanderia.
 * Se cobra por bolsa de ropa, L 200 cada una, una sola vez.
 * 
 * @author MSI
 */
public class ReservaDoble extends Reserva{
    
    //Atributos
    private int lavanderia; //0 = sin lavanderia, 1 = con lavanderia
    
    //Contructor
    public ReservaDoble(int codigo, String nombre, String identidad, String telefono, 
                        int habitacion,LocalDate entrada, LocalDate salida, boolean clienteFrecuente, 
                        boolean earlyCheckIn, boolean desayuno, int lavanderia, String atendidoPor){
        super(codigo, nombre, identidad, telefono, habitacion, entrada, salida, clienteFrecuente,
              earlyCheckIn, desayuno, atendidoPor);
        setLavanderia(lavanderia);
    }
    
    //Metodos
    @Override
    public String getTipo(){
        return "Doble";
    }
    
    @Override
    public double getPrecioNoche(){
        return 1900;
    }
    
    //Las noches por el precio y si pidio lavanderia le sumo 400 una vez
    @Override
    public double calcularCosto() {
        if (lavanderia == 1) {
            return getNoches() * getPrecioNoche() + 400;
        } 
        else {
            return getNoches() * getPrecioNoche();
        }
    }
    
    //El resumen de la doble es lo general, la lavanderia y el total
    @Override
    public String generarResumen() {
        String resumen = resumenGeneral();
        resumen = resumen + "\n" + getDetalle();
        resumen = resumen + "\nTotal: L " + calcularTotal();
        return resumen;
    }
    
   @Override
    public String getDetalle() {
        if (lavanderia == 1) {
            return "Lavanderia: Si";
        } else {
            return "Lavanderia: No";
        }
    }
    
    @Override
    public int getDatoEspecifico(){
        return lavanderia;
    }
    
    public int getLavanderia(){
        return lavanderia;
    }
    
    public void setLavanderia(int lavanderia){
        if (lavanderia < 0 || lavanderia > 4){
            agregarError("Escoja si quiere lavanderia.");
        }
        else {
            this.lavanderia = lavanderia;
        }
    }
    
}//Fin de class ReservaSuite
