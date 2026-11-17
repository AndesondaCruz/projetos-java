package polinomiorecursivo;
import java.util.Scanner;

public class PolinomioRecursivo {

    public static double calcularPolinomio(double[] a, int n, double x) {

        // Caso base: último coeficiente
        if (n == 0) {
            return a[a.length - 1];
        }

        // Índice do coeficiente correspondente
        int indice = a.length - 1 - n;

        // Chamada recursiva
        return x * calcularPolinomio(a, n - 1, x) + a[indice];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o grau do polinômio (n): ");
        int n = sc.nextInt();

        double[] coeficientes = new double[n + 1];

        System.out.println("Digite os coeficientes (a0 até a" + n + "):");

        for (int i = 0; i <= n; i++) {
            System.out.print("a" + i + ": ");
            coeficientes[i] = sc.nextDouble();
        }

        System.out.print("Digite o valor de x: ");
        double x = sc.nextDouble();

        double resultado = calcularPolinomio(coeficientes, n, x);

        System.out.println("Resultado de P" + n + "(" + x + ") = " + resultado);

        sc.close();
    }
}