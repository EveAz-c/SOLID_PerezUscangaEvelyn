# Abstract Factory (C#)

Crea familias de objetos relacionados sin depender de sus clases concretas. `IFabricaMuebles` produce una silla y una mesa del mismo estilo; `FabricaModerna` y `FabricaVictoriana` garantizan que no se mezclen estilos en el `Comedor`.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
