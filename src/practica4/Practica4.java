/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica4;

/**
 *
 * @author agust
 */
public class Practica4 {
    
    public static void main (String[] args){
    int x =0;
    pokemon a = new pokemon(); 
    /*imprimir valores iniciales al crearse el objeto a*/
    System.out.println(a.getName());
    System.out.println(a.getTipo());
    System.out.println(a.getPs());
    /*asignacion de valores a los atributos del objeto a*/
    a.setName("charizard"); 
    a.setTipo("volador");
    a.setPs("cien");
    pokemon b = new pokemon("pikachu","electrico");   
    /*imprimir valores iniciales al crearse el objeto a*/
    System.out.println(b.getName());
    System.out.println(b.getTipo());
    System.out.println(b.getPs());
            
    }
}
