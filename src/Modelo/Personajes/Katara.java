package Modelo.Personajes;

import Modelo.EnergiaInsuficienteException;
import Modelo.IMaestroAgua;
import Modelo.MaestroUnElemento;

public class Katara extends MaestroUnElemento implements IMaestroAgua
{
    public Katara()
    {
        super("Katara", "Agua", "Mujer", 14, true, 10);
    }

    public Katara(String nombre, String nacion, String genero, int edad, int nivelDeDominio)
    {
        super(nombre, nacion, genero, edad, true, nivelDeDominio);
    }


    public void atacar() throws EnergiaInsuficienteException
    {
        verificarEnergia();
        System.out.println(nombre + " ataca con control de agua");
        chorroDeAgua();
        consumirEnergia(15);
        System.out.println("Energía restante: " + energia);
    }


    @Override
    public void controlarAgua()
    {
        System.out.println(nombre + " se concentra para controlar el agua");
    }

    @Override
    public void controlarNieve()
    {
        System.out.println(nombre + " controla la nieve con precisión");
    }

    @Override
    public void chorroDeAgua()
    {
        System.out.println(nombre + " lanza un chorro de agua");
    }

    @Override
    public void balaDeAgua()
    {
        System.out.println(nombre + " crea una bala de agua y la dispara");
    }

    public String toString()
    {
        return super.toString() + "\nNivel de dominio: " + nivelDeDominio + "\nElemento: Agua";
    }
    
    @Override
    public String toFileString()
    {
        return "Maestro Agua," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia;
    }

}
