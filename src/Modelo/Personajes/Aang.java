package Modelo.Personajes;

import Modelo.*;

public class Aang extends MaestroUnElemento implements IMaestroAire, IMaestroAgua, IMaestroTierra, IMaestroFuego
{
    public Aang()
    {
        super("Aang", "Nómadas Aire", "Masculino", 12, true, 10);
    }

    @Override
    public void atacar() throws EnergiaInsuficienteException
    {
        verificarEnergia();  // Verificar si tiene energía suficiente
        System.out.println(nombre + " entra en modo Avatar");
        controlarAire();
        corrienteDeFuego();
        lanzamientoDeTierra();
        chorroDeAgua();
        System.out.println(nombre + " realiza un ataque combinado de los 4 elementos");
        consumirEnergia(20);  // El Avatar consume más energía
        System.out.println("Energía restante: " + energia);
    }


    @Override
    public void controlarAire()
    {
        System.out.println(nombre + " controla corrientes de aire");
    }

    @Override
    public void esferaDeAire()
    {
        System.out.println(nombre + " crea una esfera de aire");
    }

    @Override
    public void rafagaDeAire()
    {
        System.out.println(nombre + " lanza una ráfaga de aire");
    }

    @Override
    public void bombaDeAire()
    {
        System.out.println(nombre + " genera una bomba de aire");
    }

    @Override
    public void controlarAgua()
    {
        System.out.println(nombre + " manipula el agua");
    }

    @Override
    public void controlarNieve()
    {
        System.out.println(nombre + " controla nieve y hielo");
    }

    @Override
    public void chorroDeAgua()
    {
        System.out.println(nombre + " lanza un chorro de agua");
    }

    @Override
    public void balaDeAgua()
    {
        System.out.println(nombre + " dispara una bala de agua");
    }

    @Override
    public void levitacionDeTierra()
    {
        System.out.println(nombre + " eleva rocas del suelo");
    }

    @Override
    public void lanzamientoDeTierra()
    {
        System.out.println(nombre + " lanza rocas");
    }

    @Override
    public void paredDeTierra()
    {
        System.out.println(nombre + " crea una pared de tierra");
    }

    @Override
    public void aplastarTierra()
    {
        System.out.println(nombre + " aplasta con rocas gigantes");
    }

    // 🔥 Fuego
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
        System.out.println(nombre + " crea un cuchillo de fuego");
    }

    @Override
    public void bombaDeFuego()
    {
        System.out.println(nombre + " genera una bomba de fuego");
    }

    public String toString()
    {
        return super.toString() + "\nNivel de dominio: " + nivelDeDominio + "\nElemento: Avatar (Todos los elementos)";
    }
    
    @Override
    public String toFileString()
    {
        return "Avatar," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominio;
    }
}