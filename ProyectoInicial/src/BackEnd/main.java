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
        JugadorIA ia = new JugadorIA();

        t.poner(0, Tablero.humano);

        long inicio = System.nanoTime();
        int mejorJugada = ia.elegirMovimiento(t);
        long fin = System.nanoTime();

        double tiempoMs = (fin - inicio) / 1_000_000.0;

        System.out.println("Casilla elegida por la IA: " + mejorJugada);
        System.out.println("Nodos evaluados: " + ia.getNodosEvaluados());
        System.out.println("Tiempo de ejecucion: " + tiempoMs);

    }

}
