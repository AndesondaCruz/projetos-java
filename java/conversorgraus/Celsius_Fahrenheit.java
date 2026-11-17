package conversorgraus;
import java.util.Scanner;

public class Celsius_Fahrenheit {
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a temperatura em Celsius: ");
        double celsius = teclado.nextDouble();
        double fahrenheit = (celsius * 1.8) + 32; 
        
        System.out.printf("A temperatura em graus Fahrenheit é: %.2f", fahrenheit);

        teclado.close();

    }
}