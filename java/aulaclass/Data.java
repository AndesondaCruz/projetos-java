package aulaclass;

class Data {
    int dia, mes, ano;

        boolean dataEhValida() {
           return ano > 0 && mes > 0 && mes <= 12 && dia > 0 && dia <= 31;  
        }

        void inicializaData(int d, int m, int a) {
            dia = d;
            mes = m;
            ano = a;
        }
        void mostraData(){
            System.out.println(dia + "/" + mes + "/" + ano);
        }
        
}
