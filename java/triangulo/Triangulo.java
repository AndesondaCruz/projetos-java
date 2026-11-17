package triangulo;

public class Triangulo {
    double lado1, lado2, lado3;
    String descricao;

    void inicializaTriangulo(double v1, double v2, double v3, String d){
        lado1 = v1;
        lado2 = v2;
        lado3 = v3;
        descricao = d;
    }

    double calculaPerimetro() {
        return lado1+lado2+lado3;
    }
}
