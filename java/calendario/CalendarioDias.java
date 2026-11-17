package calendario;

import java.util.Scanner;

public class CalendarioDias {
    public static void main(String [] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um número (1 à 28) para saber em qual dia da semana do mês de fevereiro ele cai");

        int dia = teclado.nextInt();

        if(dia < 1 || dia > 28){
            System.out.println("Número inválido, digite um número entre 1 e 28");
        } else {

            int resto = (dia - 1) % 7;
            String diaSemana = "";
            

        switch (resto){

            case 0:
                diaSemana = "Domigo";
                break;           
            case 1:
                diaSemana = "Segunda-feira";
                break;
            case 2:
                diaSemana = "Terça-feira";
                break;
            case 3:
                diaSemana = "Quarta-feira";
                break;
            case 4:
                diaSemana = "Quinta-feira";
                break;
            case 5:
                diaSemana = "Sexta-feira";
                break;
            case 6:
                diaSemana = "Sábado";
                break;
        }

            System.out.println("O dia " + dia + " será uma/um " + diaSemana );

        }

        teclado.close();
    }
}