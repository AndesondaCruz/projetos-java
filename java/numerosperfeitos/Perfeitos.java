package numerosperfeitos;

public class Perfeitos {
    public static void main(String [] args){

        int numerosEncontrados = 0;
        int numero = 0;

        System.out.println("Os 4 primeiros números perfeitos são: \n");

        while(numerosEncontrados < 4) {
           
            int soma = 0;

            for(int i = 1; i <= numero / 2; i++){

                if(numero % i == 0){
                   soma += i;
                }
            }

            if (soma == numero && numero != 0){
                System.out.println(numero);
                numerosEncontrados++;
            }
            numero++;
        }

    }
}
