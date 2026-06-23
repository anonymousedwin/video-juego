package TiendaGamer;
import javax.swing.JOptionPane;
/**
 *
 * @author edwin
 */
public class Main {
    public static void main(String[]args){
        //creamos un arreglo donde guardaremos los videojuegos que tenemos en existencia
        VideoJuego[] inventario={
            new Fisico("GTA V (fisico)", 600.0),
            new Fisico("Elden Ring(fisico)", 1200.0),
            new Digital("Minecraft(digital)", 400.0),
            new Digital("Cyberpunk 2077(digital)", 1000.0),
        };
        //creamos una variable de tipo int para las opciones del menu inicializada en 0
        int opcion=0;
        /*usaremos do while para el menu para que primero se muestre el menu mientras 
        la opcion sea diferente de 5*/
        do{
            //en un tipo de dato String colocamos el menu usando el arreglo inventario
            //mandamos a llamar cada uno uno por uno como si pasaramos lista y acada uno le corresponde un numero empezando por 0
            String menu="=== BIENVENIDO A TIENDA GAMER ===\n"+
                    "Selecciona un juego del menua para que puedas ver su precio:\n\n"+
                    "1. "+ inventario[0].getTitulo()+"\n"+
                    "2. "+ inventario[1].getTitulo()+"\n"+
                    "3. "+ inventario[2].getTitulo()+"\n"+
                    "4. "+ inventario[3].getTitulo()+"\n"+
                    "5. Salir del sistema\n\n"+
                    "ingresa el numero de tu eleccion:";
            String entrada= JOptionPane.showInputDialog(menu);
            
            //esto valida si el usuario le dio cancelar para que no nos marque ningun error
            if(entrada == null){
                break;
            }
            opcion= Integer.parseInt(entrada);
            //usamos un if para saber que hace el programa cuando ingrese un numero dentro de 1 y 4
            if(opcion>=1 && opcion<=4){
                VideoJuego juegoSelec= inventario[opcion-1];
                // dentro de una variable ponemos la estructura del mensaje junto con los llamdos a la variable 
                String reporte= "=== DETALLE DE LA COMPRA ===\n"+
                        "Titulo: "+ juegoSelec.getTitulo()+"\n"+
                        "precio base: "+ juegoSelec.getPrecio()+"\n"+
                        "----------------------------------------\n"+
                        "precio final: $"+juegoSelec.calcularPrecio();
                //este if le dira al cliente los terminos y condiciones de comprar un juego fisico o digital
                if(juegoSelec instanceof Fisico){
                    reporte += "\n(el precio final incluye el costo del envio)";
                }else {
                        reporte += "\n(el precio final incluye el costo del IVA";
                }
                
                JOptionPane.showMessageDialog(null, reporte);
                
            }
            //opciones por si el usuario ingresa otro numero como el 5 u otro
            else if(opcion==5){
                JOptionPane.showMessageDialog(null, "gracias por visitar la tienda");
            }else{
                JOptionPane.showMessageDialog(null, "opcion invalida");
            }
        }while(opcion !=5);
    }
    
}
