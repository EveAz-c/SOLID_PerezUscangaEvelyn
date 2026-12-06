using namespace std;
public Casa()
{
    
}

public int Pisos { get; set; }

public string Color { get; set; } = "Sin definir";

public string Material { get; set; } = "Sin definir";

public bool TieneTecho { get; set; }

public bool TipoTecho { get; set; } = "No tiene";

public bool TieneGaraje { get; set; }

public bool Jardin { get; set; }

public bool TienePiscina { get; set; }

public void Mostrar()
{
    Console.WriteLine($"Mi casa tiene: ");
    Console.WriteLine($"Casa tiene {Pisos} piso(s) es de color {Color}");
    ");
}

