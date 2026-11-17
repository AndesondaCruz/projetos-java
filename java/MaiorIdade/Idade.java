package MaiorIdade;
import java.util.Scanner;
public class Idade {
    public static void main(String [] args){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite sua data de nascimento");
        String nasc = teclado.nextLine();
        System.out.println("Digite a data atual");
        String data_atual = teclado.nextLine();
        int idade = Integer.parseInt(data_atual) - Integer.parseInt(nasc);

        if (idade < 16) {
            System.out.println("Você é menor de idade, não pode votar");
        } else if (idade >= 16 && idade < 18) {
            System.out.println("Seu voto é opcional");
        } else if(idade >= 18 && idade <70){
            System.out.println("Seu voto é obrigatório");
        } else {
            System.out.println("Seu voto é opcional");
        }
        System.out.println("Sua idade é: " + idade  + " anos");

        teclado.close();

    }
}
