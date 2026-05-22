package Modelo;

public class DatosInvalidosException extends Exception
{
    private String lineaProblematica;
    
    public DatosInvalidosException(String mensaje, String lineaProblematica)
    {
        super(mensaje);
        this.lineaProblematica = lineaProblematica;
    }
}
