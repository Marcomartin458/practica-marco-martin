package BatallaRobots;
import java.util.Scanner;

public class batallaRobots {
	public static void main (String[] args) {
			Scanner sc= new Scanner(System.in);
			
			System.out.println("Ingresa el nombre del primer robot: ");
			String nombreRobotA= sc.nextLine();
			
			System.out.println("Ingresa el nombre del segundo robot: ");
			String nombreRobotB= sc.nextLine();
			 
			 int contador= 1;
			 int energiaRobotA = 100;
			 int energiaRobotB = 100;
			 
			 System.out.println("🤖 Bienvenido a la Batalla de Robots 🤖");
			 System.out.println(nombreRobotA+" vs "+ nombreRobotB+"\n");
					 
			 System.out.println("Introduce un número máximo de daño");
			 int max= sc.nextInt();
			 sc.nextLine();
					 
			 while (energiaRobotA > 0 && energiaRobotB > 0) {

			 System.out.println("===== Ronda "+contador+": =====");
			 int golpeA = (int)(Math.random() * (max-1)) + 1;
			 int golpeB = (int)(Math.random() * (max-1)) + 1;
			 if (golpeA == 20) {
				    System.out.println("¡" + nombreRobotA + " activa el MODO TURBO! Golpea dos veces seguidas.");
				    int newGolpeA = (int)(Math.random() * (max - 1)) + 1; // 
				    energiaRobotB -= (golpeA + newGolpeA);
				    System.out.println(nombreRobotA + " golpea con " + golpeA + " + " + newGolpeA + " = " + (golpeA + newGolpeA) + " puntos.");
				}else {
					energiaRobotB -= golpeA;
					System.out.println(nombreRobotA+" golpea con " + golpeA + " puntos.");
				}
			 if (golpeB == 20) {
				    System.out.println(" ¡" + nombreRobotB + " activa el MODO TURBO! Golpea dos veces seguidas.");
				    int newGolpeB = (int)(Math.random() * (max - 1)) + 1; 
				    energiaRobotA -= (golpeB + newGolpeB);
				    System.out.println(nombreRobotB + " golpea con " + golpeB + " + " + newGolpeB + " = " + (golpeB + newGolpeB) + " puntos.");
			 }else {
			 energiaRobotA -= golpeB;
			 System.out.println(nombreRobotB+" golpea con " + golpeB + " puntos.");
			 }
	
			 int barraA=energiaRobotA/5;
			
			 System.out.print("Energía "+ nombreRobotA +":");
			 for (int i=0;i<barraA;i++) {
				 System.out.print("#");
			 }
			 System.out.println(energiaRobotA);
			 
			 int barraB=energiaRobotB/5;
			 System.out.print("Energía "+ nombreRobotB +":");
			 for (int i=0;i<barraB;i++) {
				 System.out.print("#");
			 }
			 System.out.println(energiaRobotB+"\n");

			 contador++;
			 }
			 if (energiaRobotA > energiaRobotB) {
			 System.out.println("🏆 ¡"+ nombreRobotA+" gana la batalla!");
			 } else if (energiaRobotB > energiaRobotA) {
			 System.out.println("🏆 ¡"+nombreRobotB+" gana la batalla!");
			 } else {
			 System.out.println("🤝 ¡Empate!");
			 }
			 sc.close();
	}
}
