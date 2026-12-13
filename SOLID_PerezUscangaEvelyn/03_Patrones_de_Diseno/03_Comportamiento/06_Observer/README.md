# Observer (C#)

Notifica a varios objetos cuando otro cambia. Una `Accion` de bolsa avisa a sus observadores (`PantallaBolsa`, `AlertaCelular`) cada vez que cambia su precio; se pueden suscribir y desuscribir.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
