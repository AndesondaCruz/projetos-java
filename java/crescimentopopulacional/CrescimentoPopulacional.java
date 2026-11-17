package crescimentopopulacional;

public class CrescimentoPopulacional {
        public static void main(String [] args){

            double Hab_cidade_A = 7000;
            double Hab_cidade_B = 20000;

            double taxa_A = 0.035;
            double taxa_B = 0.01;

            int anos = 0;

            while(Hab_cidade_A < Hab_cidade_B){
                              
                Hab_cidade_A = Hab_cidade_A * (1 + taxa_A);
                Hab_cidade_B = Hab_cidade_B * (1 + taxa_B);
    
                anos++;

            }

            System.out.println("A população da cidade A agora é: " + (int) Hab_cidade_A + " \nA população da cidade B agora é: " + (int)Hab_cidade_B + "\nA cidade A demorou o total de " + anos + " anos para ultrapassar");            

        }

}
