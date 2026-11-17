package validacaodecartao;
import java.util.Calendar;
import java.util.Scanner;

public class ValidaCartao {
    public static void main(String [] args){
        String nome, numero, codigo;
        int mes, ano, mesAtual, anoAtual;
        Scanner entrada = new Scanner(System.in);
        Calendar c = Calendar.getInstance();
        boolean cartaoInvalido = false;

        mesAtual = c.get(Calendar.MONTH)+1;
        anoAtual = c.get(Calendar.YEAR);

        System.out.println("Data atual: " + mesAtual + "/" + anoAtual);

        System.out.print("nome: ");
        nome = entrada.nextLine();
        System.out.print("numero: ");
        numero = entrada.nextLine();
        System.out.print("codigo: ");
        codigo = entrada.nextLine();
        
        do{
            System.out.print("mes: ");
            mes = entrada.nextInt();
            System.out.print("ano: ");
            ano = entrada.nextInt();

            cartaoInvalido = (ano<anoAtual) || (ano<anoAtual && mes<mesAtual);

            if (cartaoInvalido) {
                System.out.printf("Cartão vencido, insira a validade novamente. ");
            }
        } while (cartaoInvalido);
        
        System.out.printf("Cartão válido.");

        entrada.close();
       
    }
}
