Guerrero guerrero1 = new Guerrero("Justin");
Mago mago1 = new Mago ("Christoper");

System.Console.WriteLine("Duelo");
System.Console.WriteLine($"{mago1.nombre} vs {guerrero1.nombre}");

while (mago1.estadoVida && guerrero1.estadoVida)
{
    System.Console.WriteLine("1.Guerrero Ataca a mago");
    System.Console.WriteLine("2. Mago ataca a guerrero");
    System.Console.WriteLine("3. Mago usa habilidad");
    System.Console.WriteLine("Elija una opcion: ");

    string? opcion = Console.ReadLine();
    if (opcion == null) break; // fin de la entrada

    switch (opcion)
    {
        case "1":
            guerrero1.Ataque(mago1);
            break;
        case "2":
            mago1.Ataque(guerrero1);
            break;
        case "3":
            mago1.UsarHabilidad();
            break;
        default:
            System.Console.WriteLine("Opcion no valida");
            break;
    }
}

if (!guerrero1.estadoVida)
{
    System.Console.WriteLine("Gana mago");
}
else if (!mago1.estadoVida)
{
    System.Console.WriteLine("Gana guerrero");
}
