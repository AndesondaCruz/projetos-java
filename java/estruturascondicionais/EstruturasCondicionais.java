package estruturascondicionais;
import java.util.Scanner;

public class EstruturasCondicionais {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Primeira nota:");
        float nota1 = teclado.nextFloat();
        System.out.println("Segunda nota:");
        float nota2 = teclado.nextFloat();
        float media = (nota1 + nota2)/2;
        System.out.println("Sua média foi:" + media);
        if (media > 9){
            System.out.println("Parabéns, você é um aluno excelente!");
        }else if ((media > 7) && (media <= 9)){
            System.out.println("Parabéns, você é um aluno bom!");
        } else {
            System.out.println("Estude mais da próxima vez!");
        }
        teclado.close();
 }
}