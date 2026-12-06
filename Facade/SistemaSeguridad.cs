using System.Reflection;
using System.Runtime.CompilerServices;

public class SistemaSeguridad
{
    private Camara camara;
    private SensorTemperatura sensor;
    private Alarma alarma;

    public SistemaSeguridad()
    {
        camara = new Camara();
        sensor = new SensorTemperatura();
        alarma = new Alarma();
    }

    public void activarSistema()
    {
        System.Console.WriteLine("==========Activando sistema =========");
        camara.encender();
        sensor.iniciar();
        alarma.habilitar();
        System.Console.WriteLine("==============Sistema activado=============");

    }
}