/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;

import java.util.ArrayList;
import java.util.Arrays;

    



/**
 *
 * @author 2DAM
 */
public class Tablero {
    
    
    private char[] celdas = new char[9];
  public static  final char humano = 'X';
 public static   final char maquina = 'O';
 public static  final char  vacia = ' ';
 private static final int[][] matriz = {
     
     {0,3,6},{1,4,7},{2,5,8}, // Columnas
     {0,1,2},{3,4,5},{6,7,8}, // Filas
     {0,4,8},{6,4,2} // Diagonales
 
 
 
 };

    public Tablero() {
   
        Arrays.fill(celdas, vacia);
    
    
    }
 
 
 
 
 
    
    
    
    
    public void poner(int pos, char ficha) {
        
        celdas[pos] = ficha;
        
        
        
    }
    
   public void quitar(int pos) {
        
       
       celdas[pos] = vacia;
       
        
    }
   
   
   public void reiniciar() {
       
       Arrays.fill(celdas, vacia);
       
   }
   
   
    
   public  boolean  estaLibre(int pos) {
        
        
 
   
         return celdas[pos] == vacia;   
           
            
      
        
    }
   
   
   public boolean estaLleno() {
 
       for(int i = 0; i<getCeldas().length; i++) {
           
           if(getCeldas()[i] == vacia) {
               

               return false;
               
           }
           
           
           
       }
       
       

       
       return true;
   }
   
    
    
public char ganador() {
    
for(int[] linea: matriz) {
    
char a = celdas[linea[0]];
char b = celdas[linea[1]];
char c = celdas[linea[2]];


if(a!= vacia && a==b && a==c) {
    
    return a;
    
}


}
    
    return vacia;
    
}


public ArrayList<Integer> movimientosLibres() {
    
    
    ArrayList<Integer> libres = new ArrayList<>();
    
    
    for(int i = 0; i<celdas.length; i++) {
        
        if(celdas[i] == vacia) {
            
            libres.add(i);
            
            
            
            
        }
        
        
        
    }
    return libres;
}

    /**
     * @return the celdas
     */
    public char[] getCeldas() {
        return celdas;
    }

    /**
     * @param celdas the celdas to set
     */
    public void setCeldas(char[] celdas) {
        this.celdas = celdas;
    }

    
    
}
