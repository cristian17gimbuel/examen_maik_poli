import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* uso de Scanner */
        Scanner gim = new Scanner(System.in);
        /* pedir datos */
        System.out.print("Por favor ingrese nombre del mundo :");
        String nombreM= gim.nextLine();
        System.out.print("Por favor ingrese el nombre del personaje 1 :");
        String nombre1= gim.nextLine();
        TipoPersonaje Personaje1 = new Personaje1(nombre1, nombreM);
        System.out.print("Por favor ingrese el nombre del personaje 2 :");
        String nombre2= gim.nextLine();
        TipoPersonaje Personaje2 = new Personaje2(nombre2, nombreM);
        System.out.print("Por favor ingrese el nombre del personaje 3 :");
        String nombre3 = gim.nextLine();
        TipoPersonaje Personaje3 = new Personaje3(nombre3, nombreM);
        /* mostrar datos */
        System.out.println("----Primer Personaje-----");
        Personaje1.mostrarAccion();
        Personaje1.mostrarSecreto();
        System.out.println("-----Segundo persoanje------");
        Personaje2.mostrarAccion();
        Personaje2.mostrarSecreto();
        System.out.println("----Tercer Personaje-----");
        Personaje3.mostrarAccion();
        Personaje3.mostrarSecreto();
        gim.close();
    }
}