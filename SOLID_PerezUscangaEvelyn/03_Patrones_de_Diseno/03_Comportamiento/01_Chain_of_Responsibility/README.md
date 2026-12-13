# Chain of Responsibility (C#)

Pasa una solicitud por una cadena de manejadores hasta que uno la atiende. Un gasto pasa por `Supervisor` → `Gerente` → `Director` según su monto; si nadie puede aprobarlo, se rechaza.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
