package Modelo.Personajes;

import Modelo.EnergiaInsuficienteException;
import Modelo.IMaestroFuego;
import Modelo.MaestroUnElemento;

public class Zuko extends MaestroUnElemento implements IMaestroFuego
{
    public Zuko()
    {
        super("Zuko", "Fuego", "Masculino", 16, true, 8);
    }

    public Zuko(String nombre, String nacion, String genero, int edad, int nivelDeDominio)
    {
        super(nombre, nacion, genero, edad, true, nivelDeDominio);
    }

    @Override
    public void atacar() throws EnergiaInsuficienteException
    {
        verificarEnergia();  // Verificar si tiene energía suficiente
        corrienteDeFuego();
        consumirEnergia(15);
        System.out.println("Energía restante: " + energia);
    }

    // 🔥 Implementación de la interfaz
    @Override
    public void corrienteDeFuego()
    {
        System.out.println(nombre + " lanza una corriente de fuego");
    }

    @Override
    public void bloqueoDeFuego()
    {
        System.out.println(nombre + " bloquea con fuego");
    }

    @Override
    public void cuchilloDeFuego()
    {
        System.out.println(nombre + " crea cuchillas de fuego");
    }

    @Override
    public void bombaDeFuego()
    {
        System.out.println(nombre + " genera una explosión de fuego");

    }

    @Override
    public String toString()
    {
        return super.toString() + "\nNivel de dominio: " + nivelDeDominio + "\nElemento: Fuego";
    }
    
    @Override
    public String toFileString()
    {
        return "Maestro Fuego," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominio;
    }
}
