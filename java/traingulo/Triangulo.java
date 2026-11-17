package traingulo;

public class Triangulo {
    double lado1, lado2, lado3;
    String descricao;

    void inicializaTriangulo(double v1, double v2, double v3, String d){
        l1 = v1;
        l2 = v2;
        l3 = v3;
        descricao = d;
    }

    double calculaPerimetro() {
        return lado1+lado2+lado3;
    }
}
