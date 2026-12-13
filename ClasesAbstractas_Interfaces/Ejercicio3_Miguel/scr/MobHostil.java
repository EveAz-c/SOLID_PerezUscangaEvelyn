package ClasesAbstractas_Interfaces.Ejercicio3_Miguel.scr;
public abstract class MobHostil{
    String nombre;
    int salud;

    public MobHostil(String nombre, int salud){
        this.nombre= nombre;
        this.salud = salud;
    }

    public void quemarEnLava(){
        this.salud -=5;
        System.out.println(nombre + " se quema en la lava. Salud restante: " + salud + "HP");
    }

    abstract void atacar();
}
