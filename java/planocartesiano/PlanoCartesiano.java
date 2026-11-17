package planocartesiano;

import java.util.Scanner;

public class PlanoCartesiano {
    public static void main (String [] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Escolha quatro números para serem escritos como pontos no plano cartesiano");

        System.out.println("Digite x1: ");
        float x1 = teclado.nextFloat();

        System.out.println("Digite y1: ");
        float y1 = teclado.nextFloat();

        System.out.println("Digite x2: ");
        float x2 = teclado.nextFloat();

        System.out.println("Digite y2: ");
        float y2 = teclado.nextFloat();

        System.out.println("\n Posição do segundo ponto em relação ao primeiro: ");

        boolean mesmaPosicao = true;

        // Horizontal
        if(x2 > x1){
            System.out.println("À direita");
            mesmaPosicao = false;
        } else if(x2 < x1) {
            System.out.println("À esquerda");
            mesmaPosicao = false;
        }

        // Vertical
        if(y2 > y1){
            System.out.println("À cima");
            mesmaPosicao = false;
        } else if(y2 < y1) {
            System.out.println("À baixo");
            mesmaPosicao = false;
        }

        // Mesma Posição
        if (mesmaPosicao) {
            System.out.println("Os dois pontos estão na mesma posição");
        }

        teclado.close();
    }
}
