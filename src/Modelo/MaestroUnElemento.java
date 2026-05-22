package Modelo;

public abstract class MaestroUnElemento extends Personaje
{
    //Va de 1 a 10
    protected int nivelDeDominio;
    
    public abstract void atacar() throws EnergiaInsuficienteException;
    
    protected void verificarEnergia() throws EnergiaInsuficienteException
    {
        if (this.energia < 10)
        {
            throw new EnergiaInsuficienteException(this.nombre, this.energia);
        }
    }

    public MaestroUnElemento()
    {
        nivelDeDominio = 0;
    }

    public MaestroUnElemento(String nombre, String nacion, String genero, int edad, boolean estaVivo, int nivelDeDominio)
    {
        super(nombre, nacion, genero, edad, true);
        this.nivelDeDominio = nivelDeDominio;
    }
    public void incrementarNivelDeDominio()
    {
        if(nivelDeDominio < 10)
        {
            nivelDeDominio++;
        }
    }

    public int getNivelDeDominio()
    {
        return nivelDeDominio;

    }
    
    @Override
    public String toFileString()
    {
        return "MaestroUnElemento," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominio;
    }
}

