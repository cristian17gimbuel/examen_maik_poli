public class TipoPersonaje {
    private String nombrePersonaje;
    private String nombreMundo;
    /* constructor */
    public TipoPersonaje (String nombrePersonaje, String nombreMundo){
        this.nombrePersonaje=nombrePersonaje;
        this.nombreMundo =nombreMundo;
    }
    /* get */
    public String getNombrePersoanje(){
        return this.nombrePersonaje;
    }
    public String getNombreMundo(){
        return this.nombreMundo;
    }
    /* Metodo */
    public void mostrarAccion(){
        System.out.println("El personaje x se llama " + getNombrePersoanje() +" del mundo " + getNombreMundo()+ " y su accion es tocar la guitarra.");
    }
    public void mostrarSecreto(){
        System.out.println("Su secreto es "+ "(" +"ir a matar a la tortuga ninja" + ")");
    }
}
