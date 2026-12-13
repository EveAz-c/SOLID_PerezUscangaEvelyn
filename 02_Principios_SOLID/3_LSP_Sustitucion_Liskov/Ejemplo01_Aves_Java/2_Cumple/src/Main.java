public class Main {
    public static void main(String[] args) {
        // Cualquier Ave puede sustituir a la clase base sin romper el programa.
        Ave[] aves = {
            new Aguila("Águila Real", 5),
            new Pinguino("Pingüino Emperador", 3)
        };

        for (Ave ave : aves) {
            System.out.println(ave.getNombre() + " " + ave.moverse());
        }

        // Solo las aves voladoras ofrecen volar().
        AveVoladora aguila = new Aguila("Águila Calva", 7);
        System.out.println(aguila.getNombre() + " " + aguila.volar());
    }
}
