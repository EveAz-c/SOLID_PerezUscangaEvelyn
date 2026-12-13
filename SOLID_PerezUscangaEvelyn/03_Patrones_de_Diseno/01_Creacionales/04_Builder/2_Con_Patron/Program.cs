public class Program
{
    public static void Main()
    {
        System.Console.WriteLine("=== Casas personalizadas (el cliente usa el builder directamente) ===");
        Casa personalizada = new CasaBuilder()
            .ConPisos(1)
            .ConColor("Azul")
            .ConTecho()
            .ConAlberca()
            .Build();

        Casa personalizadaModerna = new CasaBuilderModerna()
            .ConPisos(2)
            .ConColor("Amarillo")
            .ConMaterial()
            .ConTecho()
            .Build();

        personalizada.Mostrar();
        personalizadaModerna.Mostrar();

        System.Console.WriteLine("=== Casas predefinidas (con Director) ===");
        Director directorTradicional = new Director(new CasaBuilder());
        Director directorModerno = new Director(new CasaBuilderModerna());

        directorTradicional.ConstruirCasaBasica().Mostrar();
        directorTradicional.ConstruirCasaDeLujo().Mostrar();
        directorModerno.ConstruirCasaDeLujo().Mostrar();
    }
}
