public class Personaje1 extends TipoPersonaje{
    /* consructor */
    public Personaje1 (String nombrePersonaje, String secreto){
        super(nombrePersonaje, secreto);
    }
    /* funciones */
    @Override
    public void mostrarAccion(){
        System.out.println("Este personaje es EL DEMOLEDOR llamado " + getNombrePersoanje()+ " del REINO "+getNombreMundo() +" y su accion es decir groserias.");
    }
    public void mostrarSecreto(){
        System.out.println("Su secreto es "+ "("+"que maik no quiere a la ficha 886."+")");
    }
}