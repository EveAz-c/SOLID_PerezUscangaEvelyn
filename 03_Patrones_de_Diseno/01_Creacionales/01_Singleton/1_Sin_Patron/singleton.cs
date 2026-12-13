// EJEMPLO SIN SINGLETON BIEN HECHO: el constructor es público y "Instancia"
// devuelve un objeto nuevo cada vez, por eso el producto registrado "desaparece".
using System;
using System.Collections.Generic;

public class Producto
{
    public int Codigo;
    public int Cantidad;
    public Producto(int codigo, int cantidad)
    {
        Codigo = codigo;
        Cantidad = cantidad;
    }
}

public class AlmacenCentral
{
    public List<Producto> Productos = new List<Producto>();
    public AlmacenCentral(){}
    // PROBLEMA: cada acceso crea un almacén NUEVO, así que no hay una instancia única.
    public static AlmacenCentral Instancia => new AlmacenCentral();

    public void RegistrarProducto(Producto producto)
    {
        Productos.Add(producto);
        System.Console.WriteLine($"Registrado: {producto.Codigo}");
    }
    public void VenderProducto(int codigo, int cantidad)
    {
        
        Producto? producto = Productos.Find (p => p.Codigo == codigo);

        if(producto == null)
        {
            System.Console.WriteLine("Producto no encontrado.");
            return;
        }

        producto.Cantidad -= cantidad;
        System.Console.WriteLine($"Venta realizada. Stock: {producto.Cantidad}");
    }

    
}
public class Program
    {
        public static void Main()
        {
            AlmacenCentral.Instancia.RegistrarProducto(new Producto(676, 10));
            AlmacenCentral.Instancia.VenderProducto(676, 3);

            System.Console.WriteLine(ReferenceEquals(AlmacenCentral.Instancia, AlmacenCentral.Instancia));
        }
    }