package mediareal;
import java.util.Scanner;

public class MediaReal {
    public static void main(String [] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Digite as três notas do aluno: ");
        double n1 = teclado.nextDouble();
        double n2 = teclado.nextDouble();
        double n3 = teclado.nextDouble();

        double soma = n1 + n2 + n3;
        System.out.println("A soma das notas é: " + soma);
        
        double media = (n1 + n2 + n3) / 3;
        System.out.println("A média das notas é: " + media);

        teclado.close();
    }
}
