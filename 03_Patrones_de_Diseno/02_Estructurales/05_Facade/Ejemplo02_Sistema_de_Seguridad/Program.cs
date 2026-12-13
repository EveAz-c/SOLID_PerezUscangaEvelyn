public class Program
{
    public static void Main()
    {
        // El cliente solo conoce la fachada, no los subsistemas.
        SistemaSeguridad sistema = new SistemaSeguridad();
        sistema.ActivarSistema();
    }
}
