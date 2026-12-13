public class Aguila extends Ave {
    public Aguila(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String volar() {
        return "está volando muy alto";
    }
}
