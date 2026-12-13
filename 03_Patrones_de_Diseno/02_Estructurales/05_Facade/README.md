# Facade (C#)

Ofrece una interfaz simple para un conjunto de subsistemas.

**Ejemplo01_Cine_en_Casa:** `CineEnCasaFacade` coordina luces, proyector, amplificador y reproductor con `VerPelicula()` y `TerminarPelicula()`.

**Ejemplo02_Sistema_de_Seguridad:** `SistemaSeguridad` activa cámara, sensor de temperatura y alarma con una sola llamada.

## Cómo ejecutar

Desde esta carpeta:

```bash
cd Ejemplo01_Cine_en_Casa   # o Ejemplo02_Sistema_de_Seguridad
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
