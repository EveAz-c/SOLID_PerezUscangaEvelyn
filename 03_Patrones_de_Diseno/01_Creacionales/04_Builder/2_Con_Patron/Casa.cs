// Producto: la casa que se arma paso a paso con un Builder.
public class Casa
{
    public int Pisos { get; set; }
    public string Color { get; set; } = "Sin definir";
    public string Material { get; set; } = "Sin definir";
    public bool TieneTecho { get; set; }
    public string TipoTecho { get; set; } = "No tiene";
    public bool TieneGarage { get; set; }
    public bool TieneJardin { get; set; }
    public bool TieneAlberca { get; set; }

    public void Mostrar()
    {
        System.Console.WriteLine("Mi casa tiene:");
        System.Console.WriteLine($"  {Pisos} piso(s), color {Color}");
        System.Console.WriteLine($"  Material: {Material}");
        System.Console.WriteLine($"  Techo: {(TieneTecho ? TipoTecho : "No tiene")}");
        System.Console.WriteLine($"  Garage: {(TieneGarage ? "Sí" : "No")} | Jardín: {(TieneJardin ? "Sí" : "No")} | Alberca: {(TieneAlberca ? "Sí" : "No")}");
        System.Console.WriteLine();
    }
}
