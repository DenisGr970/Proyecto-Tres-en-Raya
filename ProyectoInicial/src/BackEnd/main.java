/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;

/**
 *
 * @author 2DAM
 */
public class main {
    
    public static void main(String[] args) {
        
        
        Tablero t = new Tablero();
 
        t.poner(4, Tablero.humano);
        System.out.println(t.movimientosLibres());
        
 JugadorAleatorio j = new JugadorAleatorio();
 
 int pos = j.elegirMovimiento(t);
        System.out.println(pos);
 
 
 
 
        
    }
    
    
    
    
    
}
