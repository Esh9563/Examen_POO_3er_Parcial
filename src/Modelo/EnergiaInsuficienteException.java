package Modelo;

public class EnergiaInsuficienteException extends Exception
{
    private String nombrePersonaje;
    private int energiaActual;
    
    public EnergiaInsuficienteException(String nombrePersonaje, int energiaActual)
    {
        super(nombrePersonaje + " tiene energía insuficiente (" + energiaActual + " puntos). ¡Necesita descansar y meditar!");
        this.nombrePersonaje = nombrePersonaje;
        this.energiaActual = energiaActual;
    }
}
