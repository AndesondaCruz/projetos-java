package loja;
import java.util.Scanner;

public class loja {
    public static void main(String [] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("-------> LOJA <-------");
        System.out.println("Setor de eletros -> código: 222");
        System.out.println("Setor cama, mesa e banho  -> código: 111");

        System.out.println("Digite o código do setor desejado ");
        int codigo = teclado.nextInt();
        System.out.println("Digite o valor do produto escolhido  ");
        float valorOriginal = teclado.nextFloat();
        float desconto;
        float valorDescontado;

        switch (codigo) {
            case 222:               
                if(valorOriginal > 500) {
                    desconto = (10f / 100) * valorOriginal;
                    valorDescontado = valorOriginal - desconto;
                    System.out.println("Setor Eletros ");
                    System.out.println("O valor final do produto após o desconto foi: " + valorDescontado);
                } else {
                    System.out.println("Valor menor que 500R$ não tem direito a desconto ");
                }
                    break;
            case 111:
                if(valorOriginal > 100) {
                    desconto = (40f / 100) * valorOriginal;
                    valorDescontado = valorOriginal - desconto;
                    System.out.println("Setor Cama, mesa e banho ");
                    System.out.println("O valor final do produto após o desconto foi: " + valorDescontado);
                } 
                else if((valorOriginal >= 50) && (valorOriginal <= 100)) {
                    desconto = (20f / 100) * valorOriginal;
                    valorDescontado = valorOriginal - desconto;
                    System.out.println("Setor Cama, mesa e banho ");
                    System.out.println("O valor final do produto após o desconto foi: " + valorDescontado);
                }
                else {
                    desconto = (10f / 100) * valorOriginal;
                    valorDescontado = valorOriginal - desconto;
                    System.out.println("Setor Cama, mesa e banho ");
                    System.out.println("O valor final do produto após o desconto foi: " + valorDescontado);
                }
                    break;
            default:
                    System.out.println("Código de setor Inválido ");
                    break;
        }

        teclado.close();  
    } 
}

// Valor da porcentagem = (porcentagem / 100) × valor total