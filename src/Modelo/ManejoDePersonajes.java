package Modelo;

import Modelo.Personajes.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ManejoDePersonajes
{
    private List<Personaje> personajes;
    private static final String archivoPersonajes = "personajes.txt";
    private static Scanner scn = new Scanner(System.in);
    
    public ManejoDePersonajes()
    {
        this.personajes = new ArrayList<>();
    }
    
    public void agregarPersonaje(Personaje personaje)
    {
        personajes.add(personaje);
        System.out.println("Personaje agregado: " + personaje.getNombre());
    }
    
    public List<Personaje> getPersonajes()
    {
        return personajes;
    }

    public Personaje crearPersonajeSinElemento()
    {
        System.out.print("\nNombre: ");
        String nombre = scn.nextLine();

        System.out.print("Nacion (Agua/Tierra/Fuego/Aire): ");
        String nacion = scn.nextLine();

        System.out.print("Genero (Masculino/Femenino): ");
        String genero = scn.nextLine();

        System.out.print("Edad: ");
        int edad = Integer.parseInt(scn.nextLine());

        return new Personaje(nombre, nacion, genero, edad, true);
    }

    public Personaje crearMaestroAgua()
    {
        System.out.println("Crear Maestro Agua");

        System.out.print("\nNombre: ");
        String nombre = scn.nextLine();

        System.out.print("Nacion: ");
        String nacion = scn.nextLine();

        System.out.print("Genero (Masculino/Femenino): ");
        String genero = scn.nextLine();

        System.out.print("Edad: ");
        int edad = Integer.parseInt(scn.nextLine());

        System.out.print("Nivel de Dominio (1-10): ");
        int nivel = Integer.parseInt(scn.nextLine());

        if (nivel < 1)
        {
            nivel = 1;
        }

        if (nivel > 10)
        {
            nivel = 10;
        }

        return new Katara(nombre, nacion, genero, edad, nivel);
    }

    public Personaje crearMaestroFuego()
    {
        System.out.println("Crear Maestro Fuego");

        System.out.print("\nNombre: ");
        String nombre = scn.nextLine();

        System.out.print("Nacion: ");
        String nacion = scn.nextLine();

        System.out.print("Genero (Masculino/Femenino): ");
        String genero = scn.nextLine();

        System.out.print("Edad: ");
        int edad = Integer.parseInt(scn.nextLine());

        System.out.print("Nivel de Dominio (1-10): ");
        int nivel = Integer.parseInt(scn.nextLine());

        if (nivel < 1)
        {
            nivel = 1;
        }

        if (nivel > 10)
        {
            nivel = 10;
        }

        return new Zuko(nombre, nacion, genero, edad, nivel);
    }

    public Personaje crearMaestroAire()
    {
        System.out.println("Crear Maestro Aire");

        System.out.print("\nNombre: ");
        String nombre = scn.nextLine();

        System.out.print("Nacion: ");
        String nacion = scn.nextLine();

        System.out.print("Genero (Masculino/Femenino): ");
        String genero = scn.nextLine();

        System.out.print("Edad: ");
        int edad = Integer.parseInt(scn.nextLine());

        System.out.print("Nivel de Dominio (1-10): ");
        int nivel = Integer.parseInt(scn.nextLine());

        if (nivel < 1)
        {
            nivel = 1;
        }

        if (nivel > 10)
        {
            nivel = 10;
        }

        return new MaestroAire(nombre, nacion, genero, edad, nivel);
    }

    public Personaje crearMaestroTierra()
    {
        System.out.println("Crear Maestro Tierra");

        System.out.print("\nNombre: ");
        String nombre = scn.nextLine();

        System.out.print("Nacion: ");
        String nacion = scn.nextLine();

        System.out.print("Genero (Masculino/Femenino): ");
        String genero = scn.nextLine();

        System.out.print("Edad: ");
        int edad = Integer.parseInt(scn.nextLine());

        System.out.print("Nivel de Dominio (1-10): ");
        int nivel = Integer.parseInt(scn.nextLine());

        if (nivel < 1)
        {
            nivel = 1;
        }

        if (nivel > 10)
        {
            nivel = 10;
        }

        return new Toph(nombre, nacion, genero, edad, nivel);
    }
    
    public void guardarPersonajes()
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoPersonajes)))
        {
            for (Personaje p : personajes)
            {
                writer.write(p.toFileString());
                writer.newLine();
            }
            System.out.println("\nPersonajes guardados exitosamente en " + archivoPersonajes);
        }
        catch (IOException e)
        {
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }
    
    public void cargarPersonajes()
    {
        File file = new File(archivoPersonajes);
        if (!file.exists())
        {
            System.out.println("No hay archivo para cargar");
            return;
        }
        
        int lineasCargadas = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivoPersonajes)))
        {
            String linea;
            while ((linea = reader.readLine()) != null)
            {
                try
                {
                    Personaje p = parsearPersonaje(linea);
                    personajes.add(p);
                    lineasCargadas++;
                }
                catch (DatosInvalidosException e)
                {
                    System.err.println("Linea invalida saltada: " + e.getMessage());
                }
            }
            System.out.println("\nPersonajes cargados: " + lineasCargadas);
        }
        catch (IOException e)
        {
            System.err.println("Error al cargar: " + e.getMessage());
        }
    }
    
    public Personaje parsearPersonaje(String linea) throws DatosInvalidosException
    {
        String[] partes = linea.split(",");
        
        if (partes.length < 7)
        {
            throw new DatosInvalidosException("Formato incorrecto - faltan campos", linea);
        }
        
        String tipo = partes[0];
        String nombre = partes[1];
        String nacion = partes[2];
        String genero = partes[3];
        int edad;
        boolean estaVivo;
        int energia;
        
        try
        {
            edad = Integer.parseInt(partes[4]);
            estaVivo = Boolean.parseBoolean(partes[5]);
            energia = Integer.parseInt(partes[6]);
        }
        catch (NumberFormatException e)
        {
            throw new DatosInvalidosException("Formato numérico inválido", linea);
        }
        
        // Validación: energía no puede ser negativa
        if (energia < 0)
        {
            throw new DatosInvalidosException("Energia negativa detectada (" + energia + ")", linea);
        }
        
        // Crear personaje según tipo
        Personaje p = null;

        switch (tipo)
        {
            case "Aang":
                p = new Aang();
                break;
            case "Katara":
                p = new Katara();
                break;
            case "Zuko":
                p = new Zuko();
                break;
            case "Sokka":
                p = new Sokka();
                break;
            case "Toph":
                p = new Toph();
                break;
            case "Personaje":
                p = new Personaje(nombre, nacion, genero, edad, estaVivo);
                break;
            default:
                throw new DatosInvalidosException("Tipo de personaje desconocido: " + tipo, linea);
        }
        
        // Actualizar energía del personaje cargado
        if (p != null)
        {
            p.setEnergia(energia);
        }
        
        return p;
    }
    
    public void mostrarPersonajes()
    {
        if (personajes.isEmpty())
        {
            System.out.println("\nNo hay personajes registrados.");
            return;
        }
        
        System.out.println("\nPersonajes creados ");

        for (int i = 0; i < personajes.size(); i++)
        {
            System.out.println("\n" + (i + 1) + ". " + personajes.get(i));
        }
    }

    public void crearPersonaje()
    {
        System.out.println("Crear nuevo personaje");

        System.out.println("\n¿Qué personaje deseas crear?");
        System.out.println("1. Aang (Avatar - Controla los 4 elementos)");
        System.out.println("2. Katara (Maestra Agua)");
        System.out.println("3. Zuko (Maestro Fuego)");
        System.out.println("4. Toph(Maestro Tierra)");
        System.out.println("5. Sokka (Guerrero - No controla ningun elemento)");
        System.out.println("6. Maestro de Agua personalizado");
        System.out.println("7. Maestro de Tierra personalizado");
        System.out.println("8. Maestro de Fuego personalizado");
        System.out.println("9. Maestro de Aire personalizado");
        System.out.println("10. Otro personaje");
        System.out.print("Opción: ");

        int tipo = Integer.parseInt(scn.nextLine());

        Personaje nuevo = null;

        switch (tipo)
        {
            case 1:
                nuevo = new Aang();
                break;
            case 2:
                nuevo = new Katara();
                break;
            case 3:
                nuevo = new Zuko();
                break;
            case 4:
                nuevo = new Toph();
                break;
            case 5:
                nuevo = new Sokka();
                break;
            case 6:
                nuevo = crearMaestroAgua();
                break;
            case 7:
                nuevo = crearMaestroTierra();
                break;
            case 8:
                nuevo = crearMaestroFuego();
                break;
            case 9:
                nuevo = crearMaestroAire();
                break;
            case 10:
                nuevo = crearPersonajeSinElemento();
                break;
            default:
                System.out.println("Opcion invalida.");
                return;
        }

        if (nuevo != null)
        {
            agregarPersonaje(nuevo);
            System.out.println("\nPersonaje creado exitosamente:");
            System.out.println(nuevo);
        }
    }

    public void probarAtaque()
    {
        if (getPersonajes().isEmpty())
        {
            System.out.println("\nNo hay personajes disponibles. Crea uno primero.");
            return;
        }

        System.out.println("Atacar");

        mostrarPersonajes();

        System.out.print("Selecciona el numero del personaje que atacara: ");
        int indice = Integer.parseInt(scn.nextLine()) - 1;

        if (indice < 0 || indice >= getPersonajes().size())
        {
            System.out.println("Indice invalido.");
            return;
        }

        Personaje p = getPersonajes().get(indice);

        try
        {
            System.out.println("Ataque");

            if (p instanceof Aang)
            {
                ((Aang) p).atacar();
            }
            else if (p instanceof Katara)
            {
                ((Katara) p).atacar();
            }
            else if (p instanceof Zuko)
            {
                ((Zuko) p).atacar();
            }
            else if (p instanceof Toph)
            {
                ((Toph) p).atacar();
            }
            else if (p instanceof Sokka)
            {
                ((Sokka) p).atacar();
            }
        }
        catch (EnergiaInsuficienteException e)
        {
            System.err.println("\n" + e.getMessage());
            System.out.println("El maestro necesita descansar y meditar");
        }
    }

    public void probarDescanso()
    {
        if (getPersonajes().isEmpty())
        {
            System.out.println("\nNo hay personajes disponibles.");
            return;
        }

        System.out.println("\nDescansar y Meditar");

        mostrarPersonajes();

        System.out.print("Selecciona el numero del personaje que descansara: ");
        int indice = Integer.parseInt(scn.nextLine()) - 1;

        if (indice < 0 || indice >= getPersonajes().size())
        {
            System.out.println("Indice invalido.");
            return;
        }

        Personaje p = getPersonajes().get(indice);
        p.descansar();
    }

}
