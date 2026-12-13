package ClasesAbstractas_Interfaces.Ejercicio3_Miguel.scr;
public class Puerta implements ActivablePorRedstone{
     @Override
    public void activar() {System.out.println("Puerta se activa");}
    
    @Override
    public void desactivar() {System.out.println("Puerta se desactiva");}
}
