package funcoes;
import java.util.Scanner;

public class FuncaoMedia {
    public static void main(String[] args) {
        double d1, d2, d3, m;
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("1 numero:");
        d1 = entrada.nextDouble();
        System.out.print("2 numero:");
        d2 = entrada.nextDouble();
        System.out.print("3 numero:");
        d3 = entrada.nextDouble();

        m = media(d1, d2, d3);

        entrada.close();
    }

    public static double media(double d1, double d2, double d3){
        return (d1+d2+d3)/3;
    }
}
