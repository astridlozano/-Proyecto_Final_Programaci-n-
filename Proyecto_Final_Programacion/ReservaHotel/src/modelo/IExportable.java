/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/*
 *
 * @author astri
 * Interfaz para los objetos que se pueden guardar en un archivo CSV
 */
public interface IExportable {
   
    
    // Devuelve los datos separados por comas, en una sola linea
    String toCSV();

}//Fin de interface IExportable
