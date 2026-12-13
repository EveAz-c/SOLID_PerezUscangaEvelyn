package ClasesAbstractas_Interfaces.Ejercicio3_Miguel.scr;
public class Piston implements ActivablePorRedstone{
    @Override
    public void activar() 
    {System.out.println("Piston se activa");}
    
    @Override
    public void desactivar() {
        System.out.println("Piston se desactiva");
    }
}
