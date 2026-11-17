package intervalo;

import java.util.Scanner;

public class intervalo {
    public static void main(String [] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um número que possa ser classificado em um intervalo de tempo em minutos: ");

        int minutos = teclado.nextInt();
        
        int dias = minutos / 1440;
        int resto = minutos % 1440;

        int horas = resto / 60;
        int minutosRestantes = resto % 60;

        System.out.println("O intervalo digitado foi: " + minutos + " minutos " + "= " + dias + " dias, " + horas + " horas e " + minutosRestantes +  " minutos  ");

        teclado.close();
    }
}
