package TiendaGamer;

/**
 *
 * @author edwin
 */
public class Digital extends VideoJuego {
    private double impuesto;

    public Digital(String titulo, double precio) {
        super(titulo, precio);
        this.impuesto=0.16;
    }

    @Override
    public double calcularPrecio() {
        return getPrecio()+(getPrecio()*impuesto);
    }

    public double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }
    
    
    
}
