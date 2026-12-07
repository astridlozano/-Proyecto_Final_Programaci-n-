/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/**
 *
 * @author astri
 */
public interface IValidable {
   
     // true si todos los datos son correctos
    boolean esValido();

    // Mensaje del primer dato incorrecto que se encontro
    String getError();
}
