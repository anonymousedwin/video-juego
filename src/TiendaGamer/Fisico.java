package TiendaGamer;

/**
 *
 * @author edwin
 */
public class Fisico extends VideoJuego {
    private double envio;
    //envio fisico quedara en 100
    public Fisico(String titulo, double precio) {
        super(titulo, precio);
        this.envio=100;
    }

    @Override
    public double calcularPrecio() {
        return getPrecio()+ envio;
    }

    public double getEnvio() {
        return envio;
    }

    public void setEnvio(double envio) {
        this.envio = envio;
    }
    
    
}
