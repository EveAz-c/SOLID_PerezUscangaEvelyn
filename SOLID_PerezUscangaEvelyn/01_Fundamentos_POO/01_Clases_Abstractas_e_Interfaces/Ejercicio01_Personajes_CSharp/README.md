# Personajes: clase abstracta e interfaz (C#)

*Expuso: Ezequiel*

`Personaje` es una clase abstracta con vida y un método `Ataque` que cada subclase implementa. `Guerrero` y `Mago` heredan de ella, y solo `Mago` implementa la interfaz `IHabilidadEspecial`. `Program.cs` es un duelo por consola: eliges quién ataca hasta que uno pierde.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
