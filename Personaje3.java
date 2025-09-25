public class Personaje3 extends TipoPersonaje{
    /* consructor */
    public Personaje3 (String nombrePersonaje, String secreto){
        super(nombrePersonaje, secreto);
    }
    
    /* funciones */
    @Override
    public void mostrarAccion(){
        System.out.println("Este personaje es CHIMUELO llamado " + getNombrePersoanje()+ " del REINO " +getNombreMundo()+" y su accion es volar en el agua.");
    }
    public void mostrarSecreto(){
        System.out.println("Su secreto es "+ "("+"que no sabe programar."+ ")");
    }
}