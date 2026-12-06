public interface ICasaBuilder
{
    ICasaBuilder ConPisos(int pisos);
    ICasaBuilder ConColor(string color);
    ICasaBuilder ConMaterial(string material);
    ICasaBuilder ConTecho(bool tieneTecho);
    ICasaBuilder ConGaraje(bool tieneGaraje);
    ICasaBuilder ConJardin(bool jardin);
    ICasaBuilder ConPiscina(bool tienePiscina);
    Casa Build();
}  
