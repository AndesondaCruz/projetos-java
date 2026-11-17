package cdu;
import java.util.Scanner;

public class cdu {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um número de três dígitos (CDU): ");
        int numeroOriginal = teclado.nextInt();

        int centena = numeroOriginal / 100;
        int dezena = (numeroOriginal / 10) % 10;
        int unidade = numeroOriginal % 10;

        int numeroReordernado = (unidade * 100) + (centena * 10) + dezena;

        System.out.println("Número original CDU: " + numeroOriginal);
        System.out.println("Número reordernado UCD: " + numeroReordernado);

        teclado.close();
    }
}
