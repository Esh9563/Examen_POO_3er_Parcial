package Modelo.Personajes;

import Modelo.IMaestroTierra;
import Modelo.MaestroUnElemento;
import Modelo.EnergiaInsuficienteException;

public class Toph extends MaestroUnElemento implements IMaestroTierra
{
    public Toph()
    {
        super("Toph Beifong", "Tierra", "Femenino", 12, true, 10);
    }

    public Toph(String nombre, String nacion, String genero, int edad, int nivelDeDominio)
    {
        super(nombre, nacion, genero, edad, true, nivelDeDominio);
    }

    @Override
    public void atacar() throws EnergiaInsuficienteException
    {
        verificarEnergia();
        lanzamientoDeTierra();
        paredDeTierra();
        System.out.println(nombre + " realiza un ataque devastador de tierra!");
        consumirEnergia(15);
        System.out.println("Energía restante: " + energia);
    }

    @Override
    public void levitacionDeTierra()
    {
        System.out.println(nombre + " levita enormes rocas con precisión");
    }

    @Override
    public void lanzamientoDeTierra()
    {
        System.out.println(nombre + " lanza rocas masivas con una patada");
    }

    @Override
    public void paredDeTierra()
    {
        System.out.println(nombre + " crea una pared impenetrable de tierra");
    }

    @Override
    public void aplastarTierra()
    {
        System.out.println(nombre + " aplasta todo a su alrededor con rocas gigantes");
    }

    @Override
    public String toString()
    {
        return super.toString() + "\nNivel de dominio: " + nivelDeDominio + "\nElemento: Tierra";
    }

    @Override
    public String toFileString()
    {
        return "Maestro Tierra," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominio;
    }
}