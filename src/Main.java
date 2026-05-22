import Modelo.*;
import Modelo.Menu;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        ManejoDePersonajes manejo = new ManejoDePersonajes();
        Menu menu = new Menu(manejo);

        manejo.cargarPersonajes();

        boolean continuar = true;

        while (continuar)
        {
            menu.mostrarMenu();
            int opcion = Integer.parseInt(scn.nextLine());

            switch (opcion)
            {
                case 1:
                    manejo.crearPersonaje();
                    break;
                case 2:
                    manejo.mostrarPersonajes();
                    break;
                case 3:
                    manejo.probarAtaque();
                    break;
                case 4:
                    manejo.probarDescanso();
                    break;
                case 5:
                    menu.guardarYSalir();
                    continuar = false;
                    break;
                case 6:
                    continuar = menu.salirSinGuardar();
                    break;
                default:
                    System.out.println("Opcion invalida. Intenta de nuevo.\n");
            }
        }

        scn.close();
    }
}
