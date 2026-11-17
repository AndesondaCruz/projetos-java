package Angulo;
import java.util.Scanner;

public class AnguloTrigonometria {
    public static void main(String[]  args){

            Scanner teclado = new Scanner(System.in);

              System.out.print("Digite o ângulo em graus:  ");
              double graus = teclado.nextDouble();

                double radianos = Math.toRadians(graus);

                    double seno = Math.sin(radianos);
                    double cosseno = Math.cos(radianos);
                    double tangente = Math.tan(radianos);

                        double cossecante = 1/seno;
                        double secante = 1/cosseno;
                        double cotangente = 1/tangente;

                            System.out.println("\nResultado:");
                            System.out.println("Radianos: " + radianos);
                            System.out.println("Seno: " + seno);
                            System.out.println("Cosseno: " + cosseno);
                            System.out.println("Tangente: " + tangente);
                            System.out.println("Cossecante: " + cossecante);
                            System.out.println("Secante: " + secante);
                            System.out.println("Cotangente: " + cotangente);

              teclado.close();
    }
}
