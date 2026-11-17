package fatorialrecursivo;
public class FatorialRecursivo {

    public static long fatorial(int n, int nivel) {

        // Cria indentação (tabs)
        String tab = "";
        for (int i = 0; i < nivel; i++) {
            tab += "\t";
        }

        // Caso base
        if (n == 0) {
            System.out.println(tab + "0! = 1 (caso base)");
            return 1;
        }

        // Mostra a chamada
        System.out.println(tab + "Calculando " + n + "! = " + n + " * " + (n - 1) + "!");

        long resultado = n * fatorial(n - 1, nivel + 1);

        // Mostra o retorno
        System.out.println(tab + "Resultado de " + n + "! = " + resultado);

        return resultado;
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println("=== Processo Recursivo do Fatorial ===\n");

        long resultado = fatorial(n, 0);

        System.out.println("\n=== Resultado Final ===");
        System.out.println(n + "! = " + resultado);
    }
}