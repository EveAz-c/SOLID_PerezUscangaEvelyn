package Prototype.Bad;

public class Motor {
    private String nombre;
    private int potencia;
    private NucleoEnergia nucleoEnergia;

    public Motor(String nombre, int potencia, NucleoEnergia nucleoEnergia) {
        this.nombre = nombre;
        this.potencia = potencia;
        this.nucleoEnergia = nucleoEnergia;
    }

    public String getNombre() {
        return nombre;
    }
    
    public int getPotencia() {
        return potencia;
    }
    
    public NucleoEnergia getNucleoEnergia() {
        return nucleoEnergia;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }
    public void setNucleoEnergia(NucleoEnergia nucleoEnergia) {
        this.nucleoEnergia = nucleoEnergia;
    }
    
}
