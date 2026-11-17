package fibonacci;

import java.util.Scanner;

public class SequenciaF {
    public static void main (String [] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o valor de n (n > 0): ");

        int n = teclado.nextInt();

        if(n <= 0) {
            System.out.println("Erro: número inválido ");
        } else {

            System.out.println(" ---->Sequência de Fibonaci<---- ");

            long a = 0;
            long b = 1;

            System.out.println(a);

            if(n > 1) {
                System.out.print(" " + b);
            }

            for(int i = 3; i <= n; i++){
                long proximo = a + b;
                System.out.print(" " + proximo);

                a = b;
                b = proximo;
            }

            teclado.close();
        }

    }
}
