# Proxy (C# y Dart)

Un objeto intermediario controla el acceso al objeto real.

**Ejemplo01_Video_CSharp:** `VideoProxy` carga el video solo la primera vez que se reproduce (proxy virtual), registra cada reproducción y bloquea películas para mayores de 18 (proxy de protección).

**Ejemplo02_Reportes_Dart:** `ProxyReporte` deja ver el reporte de ventas al administrador y se lo niega al cajero.

## Cómo ejecutar

Desde esta carpeta:

```bash
cd Ejemplo01_Video_CSharp && dotnet run
cd Ejemplo02_Reportes_Dart && dart run proxy.dart
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
