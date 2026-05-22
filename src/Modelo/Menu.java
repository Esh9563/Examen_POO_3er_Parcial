package Modelo;

import java.util.Scanner;

public class Menu
{
    ManejoDePersonajes gestor;
    Scanner scn = new Scanner(System.in);

    public Menu(ManejoDePersonajes gestor)
    {
        this.gestor = gestor;
    }

    public void mostrarMenu()
    {
        System.out.println("\n1. Crear personaje");
        System.out.println("2. Ver personajes");
        System.out.println("3. Ataques de los personajes");
        System.out.println("4. Descansar (Recuperar Energia)");
        System.out.println("5. Guardar y salir");
        System.out.println("6. Salir sin guardar");
        System.out.print("Selecciona una opcion: ");
    }

    public void guardarYSalir()
    {
        gestor.guardarPersonajes();
        System.out.println("\nDatos guardados");
        System.out.println("\nHasta pronto - Fin del programa");
    }

    public boolean salirSinGuardar()
    {
        System.out.print("\n¿Estas seguro de salir sin guardar? (s/n): ");
        String respuesta = scn.nextLine();

        if (respuesta.equalsIgnoreCase("s"))
        {
            System.out.println("\nSaliendo sin guardar");
            return false;
        }
        else
        {
            System.out.println("Regresando al menu");
            return true;
        }
    }
}
