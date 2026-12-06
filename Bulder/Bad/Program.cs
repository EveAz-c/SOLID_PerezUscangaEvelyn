using System;
public class Casa{
    public int Pisos { get; set}
    public string Color { get; set}
    public bool TieneTecho { get; set}
    public bool TieneJardin { get; set}
    public bool TieneGaraje { get; set}
    public bool TienePiscina { get; set}

    public Casa(int pisos, string color, bool tieneTecho, bool tieneJardin, bool tieneGaraje, bool tienePiscina){
        Pisos = pisos;
        Color = color;
        TieneTecho = tieneTecho;
        TieneJardin = tieneJardin;
        TieneGaraje = tieneGaraje;
        TienePiscina = tienePiscina;
    }

    public Casa (int pisos)
    :this(pisos, "blanco"){}
    public Casa (int pisos, string color)
    :this(pisos, color, true){}
    public Casa(int pisos, string color, bool techo)
    :this(pisos, color, techo, false){}
    public Casa(int pisos, string color, bool techo, bool jardin)
    :this(pisos, color, techo, jardin, false){}
    public Casa(int pisos, string color, bool techo, bool jardin, bool garaje)
    :this(pisos, color, techo, jardin, garaje, false){}
    public Casa(int pisos, string color, bool techo, bool jardin, bool garaje, bool piscina){
    :this(pisos, color, techo, jardin, garaje, piscina, false){}
    }
    
}