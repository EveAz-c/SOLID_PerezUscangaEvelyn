package ClasesAbstractas_Interfaces.Ejercicio3_Miguel.scr;
public class BloqueMusical implements ActivablePorRedstone{
    @Override
    public void activar() {System.out.println("Bloque musical se activa");}
    
    @Override
    public void desactivar() {System.out.println("Bloque musical se desactiva");}
}
