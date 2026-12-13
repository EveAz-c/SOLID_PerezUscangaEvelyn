# Template Method (C#)

Define el esqueleto de un algoritmo y deja que las subclases cambien algunos pasos. `BebidaCaliente.Preparar()` fija el orden (hervir, preparar, servir, agregar extras); `Te` y `Cafe` implementan los pasos variables.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
