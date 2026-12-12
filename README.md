# Tres en Raya — IA Invencible (Minimax + Poda Alfa-Beta)

Aplicación de escritorio en **Java (Swing)** que implementa el juego clásico del Tres en Raya con dos modos de juego: un rival **Aleatorio** y una **Inteligencia Artificial** diseñada mediante **Backtracking**, algoritmo **Minimax**, **poda Alfa-Beta** y evaluación heurística para jugar de forma óptima.

<img width="857" height="447" alt="Captura de la interfaz del juego" src="https://github.com/user-attachments/assets/9a8a7b37-facb-43f2-a122-36de35543427" />

---

## Características principales

- **Dos modos de dificultad:**
  - **IA (Minimax):** Analiza el árbol de estados del tablero mediante recursividad y *backtracking* para garantizar el empate o la victoria ante cualquier error del jugador.
  - **Aleatorio:** Selecciona movimientos válidos al azar para partidas casuales.
- **Optimizaciones del algoritmo:**
  - **Poda Alfa-Beta ($\alpha-\beta$):** Descarta ramas que no mejoran la jugada actual, reduciendo drásticamente los nodos explorados frente al Minimax puro.
  - **Priorización de movimientos:** Evalúa antes las posiciones estratégicas (`centro > esquinas > laterales`) para provocar cortes de poda más tempranos.
  - **Heurística con profundidad:** Prioriza ganar en el menor número de turnos posible y retrasar la derrota al máximo.
- **Interfaz gráfica en Java Swing:** Marcador en tiempo real (victorias, derrotas y empates), selección de quién inicia la partida y trazado visual sobre la línea ganadora.

---

## Arquitectura del proyecto

El código está organizado bajo separación de responsabilidades dentro de `ProyectoInicial/src`:

- **`BackEnd/`**
  - `Tablero.java`: Representación del estado del tablero, validación de casillas libres, detección de victoria y comprobación de empate.
  - `JugadorIA.java`: Motor de decisión basado en Minimax, poda Alfa-Beta, priorización y desempate aleatorio entre jugadas óptimas equivalentes.
  - `JugadorAleatorio.java`: Lógica de selección aleatoria entre casillas disponibles.
- **`FrontEnd/`**
  - `InterfazPrincipal.java`: Ventana principal en Swing, gestión de eventos, temporizador de turno de la máquina y renderizado de la línea ganadora.

---

## Requisitos y ejecución

- **Requisitos:** Java JDK / JRE **21** o superior.

### Opción 1: Ejecutable compilado (`.jar`)
1. Navega hasta la carpeta `ProyectoInicial/dist/`.
2. Haz doble clic sobre **`ProyectoInicial.jar`**.
3. Si tu sistema no tiene asociados los archivos `.jar` a Java 21, ábrelo desde la terminal en esa carpeta con:
   ```bash
   java -jar ProyectoInicial.jar
   
### Opción 2: Desde el código fuente (IDE)
   1. Clona el repositorio
       git clone [https://github.com/DenisGr970/Proyecto-Tres-en-Raya.git](https://github.com/DenisGr970/Proyecto-Tres-en-Raya.git)
   3. Abre la carpeta ProyectoInicial en un IDE Java
   4. Ejecuta el proyecto con RUN o F6

