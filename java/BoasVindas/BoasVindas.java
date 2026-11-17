package BoasVindas;
import java.util.Scanner;
public class BoasVindas {
        public static void main(String args[]){
            String name;
            Scanner entrada = new Scanner(System.in);

            System.out.print("Nome: ");
            name = entrada.next();

            System.out.println("Bem vindo(a) " + name + "!");

            entrada.close();
        }
} 