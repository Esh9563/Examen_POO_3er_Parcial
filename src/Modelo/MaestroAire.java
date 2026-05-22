package Modelo;

public class MaestroAire extends MaestroUnElemento implements IMaestroAire
{
    public MaestroAire(String nombre, String nacion, String genero, int edad, int nivelDeDominio)
    {
        super(nombre, nacion, genero, edad, true, nivelDeDominio);
    }
    
    @Override
    public void atacar() throws EnergiaInsuficienteException
    {
        verificarEnergia();
        System.out.println(nombre + " lanza ráfagas de viento!");
        rafagaDeAire();
        consumirEnergia(15);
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
        System.out.println(nombre + " crea una esfera de aire protectora");
    }
    
    @Override
    public void rafagaDeAire()
    {
        System.out.println(nombre + " lanza una poderosa ráfaga de aire");
    }
    
    @Override
    public void bombaDeAire()
    {
        System.out.println(nombre + " genera una bomba de aire comprimido");
    }
    
    @Override
    public String toString()
    {
        return super.toString() + "\nNivel de dominio: " + nivelDeDominio + "\nElemento: Aire";
    }
    
    @Override
    public String toFileString()
    {
        return "MaestroAire," + nombre + "," + nacion + "," + genero + "," + edad + "," + estaVivo + "," + energia + "," + nivelDeDominio;
    }
}
