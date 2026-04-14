package JFrameJanela;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Janela {
    public static void main(String[] args) {

        JFrame janela = new JFrame("Minha primeira janela");
        JLabel texto = new JLabel("Olá, mundo!");

        janela.add(texto);
        janela.setSize(600,400);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
    }
}