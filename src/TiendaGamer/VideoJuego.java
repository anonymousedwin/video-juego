package TiendaGamer;

/**
 *
 * @author edwin
 */
public abstract class VideoJuego {
    private String titulo;
    private double precio;
    
    public VideoJuego(String titulo,double precio){
        this.titulo=titulo;
        this.precio=precio;
    }
    public abstract double calcularPrecio();

    public String getTitulo() {
        return titulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    
}
