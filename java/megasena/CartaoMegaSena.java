package megasena;

public class CartaoMegaSena {
    public static void main(String [] args) {

        System.out.println("-----> Cartão Mega-Sena <-----\n");

        for(int i = 1; i <= 60; i++){

            System.out.printf("%02d ", i);

            if(i % 10 == 0){
                System.out.println();
            }
            
        }

    }

    

}