PASS THE CALCULATOR
Proyecto de Programación en Java

Descripción general
Pass the Calculator es un juego por turnos hecho en Java para dos o tres jugadores. Cada jugador elige números del uno al nueve, como si estuviera pulsando las teclas de una calculadora. El objetivo es no alcanzar ni superar el número meta elegido al principio de la partida. El jugador que iguala o supera ese número pierde. El programa no usa listas ni matrices, solo variables simples, bucles, condicionales y fórmulas matemáticas.

Reglas del juego

Pueden jugar dos o tres personas.

Cada jugador introduce su nombre al comienzo.

Se elige un número objetivo entre 10 y 99. Si el jugador escribe -1, el programa elige un número aleatorio dentro de ese rango.

En cada turno, el jugador elige un número del 1 al 9.

A partir del segundo turno, el número elegido debe estar en la misma fila o columna que el número anterior, siguiendo la distribución de un teclado de calculadora:
7 8 9
4 5 6
1 2 3

No se puede repetir el mismo número que el turno anterior.

Todos los números se suman a un total acumulado.

Si un jugador hace que el total sea igual o mayor que el objetivo, pierde.

Estructura del programa
El proyecto tiene dos archivos Java:
Player.java: representa a un jugador y guarda su nombre. Se hizo pensado para otro uso pero como utilizar Ids de jugador pero quedó relegado a esta función.
Program.java: contiene la lógica completa del juego.

Player.java
Esta clase define cómo es un jugador. Tiene un único dato, el nombre, y dos métodos para leerlo y cambiarlo. No tiene más información porque el juego no la necesita.

Program.java
Es el archivo principal donde ocurre todo el juego. Se divide en varias partes:

Presentación: muestra el título y explica las reglas.

Creación de jugadores: pide cuántos juegan (2 o 3) y solicita los nombres.

Elección del objetivo: pide el número meta entre 10 y 99 o genera uno aleatorio si se escribe -1.

Bucle principal: controla los turnos, las elecciones de números y las comprobaciones.

Final del juego: muestra quién pierde cuando el total alcanza o supera el objetivo.

Durante la partida, el programa mantiene varias variables:
total: la suma acumulada de los números elegidos.
lastNumber: el último número jugado.
firstMove: indica si es la primera jugada (en ese caso cualquier número vale).
currentTurn: guarda quién juega (jugador 1, 2 o 3).

En cada turno:

Se determina a quién le toca jugar.

Se pide un número entre 1 y 9.

Si el número no está en ese rango, se vuelve a pedir.

El movimiento se valida con una fórmula matemática que determina si está en la misma fila o columna que el número anterior.

Si no cumple las condiciones, el jugador repite su turno.

Si es válido, el número se suma al total y se actualizan los datos.

Si el total llega o supera el objetivo, ese jugador pierde y el juego termina.

Si no, el turno pasa al siguiente jugador.

Validación matemática
El programa usa fórmulas para comprobar si dos números están en la misma fila o columna del teclado.
Una función calcula la fila del número y otra calcula la columna.
Luego, el juego compara ambos valores: si coinciden en fila o columna, el movimiento es válido; si no, no lo es.
Esto evita usar listas o tablas y mantiene el código sencillo.
nota: se puede hacer utilizando condicionales pero es mas engorroso

Conceptos de programación utilizados
Clases y objetos: para representar jugadores.
Variables: para guardar información.
Bucles: para repetir turnos y validar entradas.
Condicionales: para tomar decisiones según las reglas.
Funciones: para organizar el código en partes reutilizables.
Entrada por teclado: para que los jugadores escriban sus elecciones.

Ejemplo de partida

Se eligen dos jugadores: Edgar y Paula.

El objetivo aleatorio es 25.

x elige 7 → total 7.

y elige 8 → total 15 (válido, misma fila).

x elige 9 → total 24 (válido, misma fila).

y elige 6 → total 30 (válido, misma columna).

El total supera el objetivo → y pierde.

Conclusión
Pass the Calculator es un juego educativo que muestra cómo aplicar las bases de la programación estructurada en Java. Combina clases, bucles, condicionales y funciones matemáticas sencillas para crear un programa divertido e interactivo que no necesita estructuras avanzadas. El código es claro y fácil de entender.