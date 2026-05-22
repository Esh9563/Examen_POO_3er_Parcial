package Modelo;

public class Personaje
{
    protected String nombre;
    protected String nacion;
    protected String genero;
    protected int edad;
    protected boolean estaVivo;
    protected int energia;

    public Personaje()
    {
        nombre = " ";
        nacion = " ";
        genero = " ";
        edad = 0;
        estaVivo = true;
        energia = 100;
    }

    public Personaje(String nombre, String nacion, String genero, int edad, boolean estaVivo)
    {
        this.nombre = nombre;
        this.nacion = nacion;
        this.genero = genero;
        this.edad = edad;
        this.estaVivo = estaVivo;
        this.energia = 100;
    }

    public String getNombre()
    {
        return nombre;
    }

    public String getNacion()
    {
        return nacion;
    }

    public String getGenero()
    {
        return genero;
    }

    public int getEdad()
    {
        return edad;
    }

    public boolean isEstaVivo()
    {
        return estaVivo;
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public void setNacion(String nacion)
    {
        this.nacion = nacion;
    }

    public void setGenero(String genero)
    {
        this.genero = genero;
    }

    public void setEdad(int edad)
    {
        this.edad = edad;
    }

    public void setEstaVivo(boolean estaVivo)
    {
        this.estaVivo = estaVivo;
    }

    public int getEnergia()
    {
        return energia;
    }

    public void setEnergia(int energia)
    {
        this.energia = energia;
    }

    public void descansar()
    {
        this.energia += 20;

        if (this.energia > 100)
        {
            this.energia = 100;
        }

        System.out.println(nombre + " descansa y recupera energía. Energía actual: " + energia);
    }

    public void consumirEnergia(int cantidad)
    {
        this.energia -= cantidad;

        if (this.energia < 0)
        {
            this.energia = 0;
        }
    }

    public String toFileString()
    {
        return "Personaje," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia;
    }

    @Override
    public String toString()
    {
        return "Nombre: " + nombre +
                "\nNacion: " + nacion +
                "\nGenero: " + genero +
                "\nEdad: " + edad +
                "\nEstado: " + (estaVivo ? "Vivo" : "Muerto") +
                "\nEnergía: " + energia;
    }
}
