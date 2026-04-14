package menor;

import java.util.Scanner;

public class menor {
    public static void main(String [] args){

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        int n1 = teclado.nextInt();
        System.out.println("Digite o segundo número: ");
        int n2 = teclado.nextInt();
        System.out.println("Digite o terceiro número: ");
        int n3 = teclado.nextInt();

        if((n1 < n2) && (n2 < n3)){
            System.out.println("O primeiro número digitado é o menor: " + n1);
        } else if  ((n2 < n1) && (n1 < n3)){
            System.out.println("O segundo número digitado é o menor: " + n2);
        } else {
            System.out.println("O terceiro número digitado é o menor: " + n3);
        }


        teclado.close();

    }
}
