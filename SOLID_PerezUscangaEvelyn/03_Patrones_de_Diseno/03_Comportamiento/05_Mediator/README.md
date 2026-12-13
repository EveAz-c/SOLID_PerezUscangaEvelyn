# Mediator (C#)

Centraliza la comunicación entre objetos. Los `Participante` no se hablan directamente: envían todo a la `SalaChat`, que reparte mensajes públicos y privados.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
