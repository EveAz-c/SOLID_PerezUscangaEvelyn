// Patrón Proxy (de protección) en Dart.
// El proxy controla el acceso al reporte real según los permisos del usuario.

// Sujeto: interfaz común del objeto real y del proxy
abstract class IReporte {
  void mostrar();
}

// Sujeto real: el reporte de ventas
class ReporteVentas implements IReporte {
  @override
  void mostrar() {
    print(r'Ventas del día: $2,500');
  }
}

// Proxy: decide si deja pasar la petición al objeto real
class ProxyReporte implements IReporte {
  final ReporteVentas _reporte = ReporteVentas();
  final bool esAdministrador;

  ProxyReporte(this.esAdministrador);

  @override
  void mostrar() {
    if (esAdministrador) {
      _reporte.mostrar();
    } else {
      print('Acceso denegado por falta de permisos');
    }
  }
}

void main() {
  print('Acceso del administrador:');
  IReporte accesoAdmin = ProxyReporte(true);
  accesoAdmin.mostrar();

  print('Acceso del cajero:');
  IReporte accesoCajero = ProxyReporte(false);
  accesoCajero.mostrar();
}
