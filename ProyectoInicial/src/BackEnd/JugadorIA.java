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
public class JugadorIA {

    private static int[] PRIORIDAD = {4, 0, 2, 6, 8, 1, 3, 5, 7};
    private int nodosEvaluados = 0;
    private static int PROFUNDIDAD_MAX = 9;

    /**
     * @return the PRIORIDAD
     */
    public static int[] getPRIORIDAD() {
        return PRIORIDAD;
    }

    /**
     * @param aPRIORIDAD the PRIORIDAD to set
     */
    public static void setPRIORIDAD(int[] aPRIORIDAD) {
        PRIORIDAD = aPRIORIDAD;
    }

    /**
     * @return the nodosEvaluados
     */
    public int getNodosEvaluados() {
        return nodosEvaluados;
    }

    /**
     * @param nodosEvaluados the nodosEvaluados to set
     */
    public void setNodosEvaluados(int nodosEvaluados) {
        this.nodosEvaluados = nodosEvaluados;
    }

    /**
     * @return the PROFUNDIDAD_MAX
     */
    public static int getPROFUNDIDAD_MAX() {
        return PROFUNDIDAD_MAX;
    }

    /**
     * @param aPROFUNDIDAD_MAX the PROFUNDIDAD_MAX to set
     */
    public static void setPROFUNDIDAD_MAX(int aPROFUNDIDAD_MAX) {
        PROFUNDIDAD_MAX = aPROFUNDIDAD_MAX;
    }

    public ArrayList<Integer> ordenarMovimientos(Tablero t) {

        ArrayList<Integer> posicionesLibres = new ArrayList<>();

        for (int i = 0; i < getPRIORIDAD().length; i++) {

            int pos = getPRIORIDAD()[i];

            if (t.estaLibre(pos)) {

                posicionesLibres.add(pos);

            }

        }

        return posicionesLibres;
    }

    private int evaluar(Tablero t, int profundidad) {

        int contador = 0;

        if (t.ganador() == Tablero.maquina) {

            return 100 - profundidad;

        } else if (t.ganador() == Tablero.humano) {

            return -100 + profundidad;
        } else if (t.estaLleno()) {

            return 0;

        }

        for (int i = 0; i < Tablero.matriz.length; i++) {

            int contadorH = 0;
            int contadorM = 0;

            for (int j = 0; j < Tablero.matriz[i].length; j++) {

                int pos = Tablero.matriz[i][j];

                if (t.getCeldas()[pos] == Tablero.maquina) {

                    contadorM++;

                } else if (t.getCeldas()[pos] == Tablero.humano) {

                    contadorH++;

                }

            }

            if (contadorM == 2 && contadorH == 0) {
                contador += 10;
            }
            if (contadorM == 1 && contadorH == 0) {
                contador += 1;
            }
            if (contadorH == 2 && contadorM == 0) {
                contador -= 10;
            }
            if (contadorH == 1 && contadorM == 0) {
                contador -= 1;
            }

        }

        return contador;

    }

    private int minimax(Tablero t, int profundidad, int alfa, int beta, boolean turnoIA) {

        nodosEvaluados++;

        if (t.ganador() != Tablero.vacia || t.estaLleno() || profundidad == PROFUNDIDAD_MAX) {

            return evaluar(t, profundidad);

        }

        ArrayList<Integer> movimientos = ordenarMovimientos(t);

        if (turnoIA) {

            int mejor = Integer.MIN_VALUE;

            for (int pos : movimientos) {

                t.poner(pos, Tablero.maquina);

                int valor = minimax(t, profundidad + 1, alfa, beta, false);
                t.quitar(pos);

                if (valor > mejor) {
                    mejor = valor;
                }
                if (mejor > alfa) {
                    alfa = mejor;
                }
                if (beta <= alfa) {
                    break;
                }
            }
            return mejor;
        } else {

            int mejor = Integer.MAX_VALUE;

            for (int pos : movimientos) {

                t.poner(pos, Tablero.humano);
                int valor = minimax(t, profundidad + 1, alfa, beta, true);
                t.quitar(pos);

                if (valor < mejor) {
                    mejor = valor;
                }
                if (mejor < beta) {
                    beta = mejor;
                }
                if (beta <= alfa) {
                    break;
                }
            }
            return mejor;
        }

    }

    public int elegirMovimiento(Tablero t) {

        nodosEvaluados = 0;

        int mejorValor = Integer.MIN_VALUE;
        ArrayList<Integer> mejoresPosiciones = new ArrayList<>();

        ArrayList<Integer> movimientos = ordenarMovimientos(t);

        for (int i = 0; i < movimientos.size(); i++) {
            int pos = movimientos.get(i);

            t.poner(pos, Tablero.maquina);
            int valor = minimax(t, 0, -1000, 1000, false);
            t.quitar(pos);

            if (valor > mejorValor) {
                mejorValor = valor;
                mejoresPosiciones.clear();
                mejoresPosiciones.add(pos);
            } else if (valor == mejorValor) {
                mejoresPosiciones.add(pos);
            }
        }

        Random random = new Random();
        return mejoresPosiciones.get(random.nextInt(mejoresPosiciones.size()));

    }

}
