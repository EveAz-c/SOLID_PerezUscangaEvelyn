package Prototype.Bad;

public class Nave {
    private String nombre;
    private int escudo;
    private Motor motor;
    private List<Arma> armas;
    private Tripulacion tripulacion;

    public Nave(String nombre, int escudo, Motor motor, List<Arma> armas, Tripulacion tripulacion) {
        this.nombre = nombre;
        this.escudo = escudo;
        this.motor = motor;
        this.armas = armas;
        this.tripulacion = tripulacion;
    }
    public String getNombre() {
        return nombre;
    }
    public int getEscudo() {
        return escudo;
    }
    public Motor getMotor() {
        return motor;
    }
    public List<Arma> getArmas() {
        return armas;
    }
    public Tripulacion getTripulacion() {
        return tripulacion;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setEscudo(int escudo) {
        this.escudo = escudo;
    }
    public void setMotor(Motor motor) {
        this.motor = motor;
    }
    public void setArmas(List<Arma> armas) {
        this.armas = armas;
    }
    public void setTripulacion(Tripulacion tripulacion) {
        this.tripulacion = tripulacion;
    }
    public mostrar(int indice){
        System.out.println( "[" + indice + "]" + nombre + " - Escudo: " + escudo + " - Motor: " + motor.getNombre() + " - Potencia: " + motor.getPotencia() + " - Nucleo: " + motor.getNucleoEnergia().getNombre() + "(" + motor.getNucleoEnergia().getCapacidad() + ")" + " - Tripulacion: " + tripulacion.toString());
    }
    


}
