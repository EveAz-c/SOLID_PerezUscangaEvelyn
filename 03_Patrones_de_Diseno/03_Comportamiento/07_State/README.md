# State (C#)

Cambia el comportamiento de un objeto según su estado. Un `Pedido` pasa por `Pendiente` → `Enviado` → `Entregado` o `Cancelado`, y cada estado decide qué se puede hacer.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
