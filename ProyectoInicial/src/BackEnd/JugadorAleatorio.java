/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author 2DAM
 */
public class JugadorAleatorio {
    
Random random = new Random();
    
    
public int elegirMovimiento(Tablero t) {
    
    ArrayList<Integer> libres = t.movimientosLibres();
    
    int indice = random.nextInt(libres.size());
    
    return libres.get(indice);
    
}
    
 
    

    
    
    
}
