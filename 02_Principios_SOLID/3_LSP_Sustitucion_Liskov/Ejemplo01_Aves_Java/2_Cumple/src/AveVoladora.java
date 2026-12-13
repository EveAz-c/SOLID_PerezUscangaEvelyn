public abstract class AveVoladora extends Ave {
    public AveVoladora(String nombre, int edad) {
        super(nombre, edad);
    }

    public abstract String volar();

    @Override
    public String moverse() {
        return volar();
    }
}
