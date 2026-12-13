public class Pinguino extends Ave {
    public Pinguino(String nombre, int edad) {
        super(nombre, edad);
    }

    public String nadar() {
        return "está nadando";
    }

    @Override
    public String moverse() {
        return nadar();
    }
}
