package naipe;
import java.util.Scanner;


public class baralho {
  public static void main(String [] args){
    Scanner teclado = new Scanner(System.in);

    System.out.println("------- Baralho -------");
    System.out.println("Escolha o valor da carta entre 1 a 13 ");
    int valorCarta = teclado.nextInt();

    System.out.println("--------- Escolha um naipe ---------");    
    System.out.println("-- 1 = ouro, 2 = paus, 3 = copas e 4 = espadas --");
    int naipe = teclado.nextInt();

    switch (valorCarta) {
        case 1:
            System.out.print(" ás");
            break;
        case 2:
            System.out.print("dois");
            break;
        case 3:
            System.out.print("três");
            break;
        case 4:
            System.out.print("quatro");
            break;
        case 5:
            System.out.print("cinco");
            break;
        case 6:
            System.out.print("seis");
            break;
        case 7:
            System.out.print("sete");
            break;
        case 8:
            System.out.print("oito");
            break;
        case 9:
            System.out.print("nove");
            break;
        case 10:
            System.out.print("dez");
            break;
        case 11:
            System.out.print("onze");
            break;
        case 12:
            System.out.print("doze");
            break;
        case 13:
            System.out.print("treze");
            break;
        default:
            System.out.print("Número inserido invalido");
            
            
    }  

    switch (naipe){
        case 1:
            System.out.print(" de ouro ");
            break;
        case 2:
            System.out.print(" de paus ");
            break;
        case 3:
            System.out.print(" de copas ");
            break;
        case 4:
            System.out.print(" de espadas ");
            break;
        default:
            System.out.print("Naipe inserido invalido");
            
    }


    teclado.close();
  }  
}
