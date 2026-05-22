package Modelo.Personajes;

import Modelo.EnergiaInsuficienteException;
import Modelo.Personaje;

public class Sokka extends Personaje
{
    public Sokka()
    {
        super("Sokka", "Agua", "Hombre", 15, true);
    }

    public void atacar() throws EnergiaInsuficienteException
    {
        if (energia < 10)
        {
            throw new EnergiaInsuficienteException(nombre, energia);
        }
        System.out.println(nombre + " ataca con su boomerang");
        consumirEnergia(10);
        System.out.println("Energía restante: " + energia);
    }

    public void usarEspada()
    {
        System.out.println(nombre + " usa la espada para atacar y defenderse");
    }
    
    @Override
    public String toFileString()
    {
        return nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia;
    }

}