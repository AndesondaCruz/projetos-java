package recursiva;

public class PotenciaRecursiva {

    public static int potencia(int base, int expoente) {

        if (expoente < 1) {
            throw new IllegalArgumentException("Expoente deve ser >= 1");
        }

        if (expoente == 1) {
            return base;
        }

        return base * potencia(base, expoente - 1);
    }

    public static void main(String[] args) {

        int base = 3;
        int expoente = 4;

        int resultado = potencia(base, expoente);

        System.out.println("Resultado: " + resultado);
    }
}