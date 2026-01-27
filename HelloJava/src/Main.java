import java.util.Scanner;

public class Main {
    public static void saludar(String nombre) {
        System.out.println("Hola "+nombre+" ,eres un hijo de la gran puta si no fuese ilegal te arrancaba los brazos y te pegaba con ellos");
        
    }
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Como te llamas trozo de mierda");
        String name=scanner.nextLine();
        
        saludar(name);

        System.out.println("Hola Mundo!");

        
        System.out.println("Introduceme un numero entero: ");
        int numeroEntero= scanner.nextInt();

        
        System.out.println("Por favor introduce otro numero me voy a volver loco te odio tu familia no te quiere");
        int numeroEntero2= scanner.nextInt();

        scanner.close();

        int suma= numeroEntero+numeroEntero2;
        int resta= numeroEntero-numeroEntero2;

        System.out.println ("Adam gilipollas la suma de tus numeros de los cojones es "+ suma+ " y la resta de los huevos es "+ resta);

        


    }
}
