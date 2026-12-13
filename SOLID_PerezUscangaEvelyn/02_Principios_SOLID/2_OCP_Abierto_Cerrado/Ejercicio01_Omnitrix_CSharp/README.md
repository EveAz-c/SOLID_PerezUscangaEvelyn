# OCP: el Omnitrix (C#)

*Expuso: Harry*

El núcleo (`Omitrix`, `GestorDeAliens`) trabaja solo con la interfaz `IAlien`. Para agregar un alien nuevo se crea una clase, sin modificar el núcleo. Incluye fusiones con genéricos, una forma suprema por herencia y una fábrica a partir de muestras de ADN. Ver [APUNTES.md](APUNTES.md).

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
