package MC.mundoPoliformico0001;

//* *
// Imagina que el "mundo" del juego actualiza t0d0 lo que existe cada cierto tiempo.
// Siendo que no importa saber que tipo de clase son los objetos que existen ese "mundo".
// Usar un metodo update(), que se ejecuta cada tick y actualiza T0D0!
// Usar un metodo render(). Muestra lo que ha pasado con T0D0 despues de cada update().
// *

import java.util.Scanner;

public class MC {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String res;
        Mundo tuMama = new Mundo();
        tuMama.cambiarHora(0);

        tuMama.spawnearEntidadesIniciales();

        tuMama.render();

        while (true) {
            System.out.println("\nQuieres avanzar un tick? (y/n)");
            res = input.nextLine();
            if (res.equalsIgnoreCase("y")) {
                tuMama.update();
                tuMama.commit();
                tuMama.render();
                System.out.println(">>> FIN TICK");
            } else if (res.equalsIgnoreCase("n")) {
                System.out.println(">>> FINALIZANDO PROGRAMA");
                break;
            }

        }
    }
}
