// Director: conoce el orden de los pasos para construir casas predefinidas.
public class Director
{
    private readonly ICasaBuilder _builder;

    public Director(ICasaBuilder builder)
    {
        _builder = builder;
    }

    public Casa ConstruirCasaBasica()
    {
        return _builder
            .ConPisos(1)
            .ConColor("Verde menta")
            .ConMaterial()
            .ConTecho()
            .Build();
    }

    public Casa ConstruirCasaDeLujo()
    {
        return _builder
            .ConPisos(4)
            .ConColor("Blanco ostión")
            .ConMaterial()
            .ConTecho()
            .ConGarage()
            .ConJardin()
            .ConAlberca()
            .Build();
    }
}
