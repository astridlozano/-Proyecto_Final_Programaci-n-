/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/*
 *La usan las clases que revisan si sus datos estan bien.
 * 
 * @author astri
 */
public interface IValidable {
   
     // true si todos los datos estan bien
    boolean esValido();

    // Mensaje del primer dato que estaba mal
    String getError();
}//Fin de interface IValidable
