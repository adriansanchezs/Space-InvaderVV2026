# language: es
Característica: Jugabilidad básica de Space Invaders
  Como jugador de Space Invaders
  Quiero poder mover la nave, disparar a los alienígenas y recibir impactos de bombas
  Para validar las mecánicas principales del juego en las pruebas de aceptación

  Antecedentes:
    Dado que se inicia una nueva partida de Space Invaders
    Y el tablero y la nave del jugador están inicializados en estado activo

  Escenario: Mover la nave de izquierda a derecha dentro de los bordes del tablero
    Dado que la nave del jugador se encuentra en una posición horizontal válida del tablero
    Cuando el jugador pulsa la tecla de dirección izquierda
    Entonces la coordenada X de la nave disminuye
    Cuando el jugador pulsa la tecla de dirección derecha
    Entonces la coordenada X de la nave aumenta
    Y si la nave alcanza el borde izquierdo o el borde derecho no se sale de los límites del tablero

  Escenario: Disparar a un alienígena visible y destruirlo
    Dado que existe un alienígena visible en el tablero
    Y el contador de alienígenas eliminados está inicializado
    Cuando el jugador realiza un disparo que impacta en la posición del alienígena
    Entonces el alienígena queda marcado como destruido
    Y el disparo desaparece del tablero
    Y el contador de alienígenas eliminados se incrementa en 1

  Escenario: Ser eliminado por una bomba alienígena activa
    Dado que la nave del jugador está visible en el tablero
    Y existe una bomba alienígena activa en trayectoria de colisión con la nave
    Cuando la bomba impacta contra la nave del jugador
    Entonces la bomba se marca como destruida
    Y la nave del jugador queda marcada como destruida
