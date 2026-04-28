package primorecursivo;
public class PrimoRecursivo {

    public static boolean ehPrimo(int n, int divisor) {

        // Casos inválidos
        if (n < 2) {
            return false;
        }

        // Se passou da raiz → é primo
        if (divisor * divisor > n) {
            return true;
        }

        // Se encontrou divisor → não é primo
        if (n % divisor == 0) {
            return false;
        }

        // Chamada recursiva
        return ehPrimo(n, divisor + 1);
    }

    public static void main(String[] args) {

        int numero = 29;

        if (ehPrimo(numero, 2)) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");
        }
    }
}