package mdc;
public class MDCRecursivo {

    public static int mdc(int m, int n) {

        // Garantir valores positivos (robustez)
        m = Math.abs(m);
        n = Math.abs(n);

        // Regra 1: se n > m, troca
        if (n > m) {
            return mdc(n, m);
        }

        // Regra 2: caso base
        if (n == 0) {
            return m;
        }

        // Regra 3: chamada recursiva
        return mdc(n, m % n);
    }

    public static void main(String[] args) {

        int m = 48;
        int n = 18;

        int resultado = mdc(m, n);

        System.out.println("MDC(" + m + ", " + n + ") = " + resultado);
    }
}