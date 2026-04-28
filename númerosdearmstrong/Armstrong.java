package númerosdearmstrong;

public class Armstrong {
    public static void main(String[] args) {
        
        System.out.println("Números de 3 algarismos que satisfazem a condição: ");

        for(int n = 100; n <= 999; n++){

            int unidade = n % 10;
            int dezena = (n / 10) % 10;
            int centena = n / 100;

            int soma = (int) Math.pow(unidade, 3)
                     + (int) Math.pow(dezena, 3)
                     + (int) Math.pow(centena, 3);

            if (soma == n){
                System.out.println(n);
            }

        }

    }
}
