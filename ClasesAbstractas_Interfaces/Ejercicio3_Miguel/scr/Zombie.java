package ClasesAbstractas_Interfaces.Ejercicio3_Miguel.scr;
public class Zombie extends MobHostil{
    public Zombie(){
        super("Zombie",20 );
    }
    @Override
    void atacar(){
        System.out.println("El Zombie va hacia a ti y te golpea con las manos.");
    }
    
}
