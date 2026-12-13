# Object Pool (C#)

Reutiliza objetos costosos de crear. `PoolConexiones` crea como máximo dos `Conexion`, las presta y, al devolverlas, las reinicia para volver a usarlas.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
