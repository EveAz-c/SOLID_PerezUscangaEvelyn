// Fachada: ofrece una sola operación sencilla que coordina varios subsistemas.
public class SistemaSeguridad
{
    private readonly Camara camara;
    private readonly SensorTemperatura sensor;
    private readonly Alarma alarma;

    public SistemaSeguridad()
    {
        camara = new Camara();
        sensor = new SensorTemperatura();
        alarma = new Alarma();
    }

    public void ActivarSistema()
    {
        System.Console.WriteLine("========== Activando sistema ==========");
        camara.Encender();
        sensor.Iniciar();
        alarma.Habilitar();
        System.Console.WriteLine("========== Sistema activado ==========");
    }
}
