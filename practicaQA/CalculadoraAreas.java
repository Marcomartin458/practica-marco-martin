package practicaQA;

public class CalculadoraAreas {
    private static final MyScanner sc= new MyScanner();
    public static void main(String[] args) {


        System.out.println("--- GeoCalc v1.0 (Java Edition) ---");

        int opcion =sc.pedirNumero ("Seleccione (1) Círculo o (2) Rectángulo: ");

        if (opcion == 1) {
            boolean flag = true;
            do{
                double radio= sc.pedirDecimal("Introduce el radio: ");
                if(radio<=0){
                    System.out.println("El radio debe ser mayor a 0");
                    flag = false;
                } else {
                    // Especificación dice: Pi * r * r
                    double area = 3.14 * radio * radio;
                    System.out.println("Resultado: " + area);
                    flag = true;

                }
            }while (!flag);



        } else if (opcion == 2) {
            boolean flag = true;
            do{
                double base=sc.pedirDecimal("Introduce la base: ");

                double altura=sc.pedirDecimal("Introduce la altura: ");
                if(base<=0||altura<=0){
                    System.out.println("La base y la altura deben ser mayor a 0");
                    flag = false;
                } else {
                    // Especificación dice: base * altura
                    double area = base * altura;
                    System.out.println("Resultado: " + area);
                    flag = true;
                }
            } while (!flag);
        }
    }
}

