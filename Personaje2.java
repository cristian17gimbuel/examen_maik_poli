public class Personaje2 extends TipoPersonaje{
    /* consructor */
    public Personaje2 (String nombrePersonaje, String secreto){
        super(nombrePersonaje, secreto);
    }
    
    /* funciones */
    @Override
    public void mostrarAccion(){
        System.out.println("Este personaje es TORRTUGA NINJA llamado " + getNombrePersoanje()+ " del REINO " +getNombreMundo()+" y su accion es apagar velas con las pestañas.");
    }
    public void mostrarSecreto(){
        System.out.println("Su secreto es "+ "("+"no decir que maik no se baña"+ ")");
    }
}