import javax.swing.*;
import java.util.Scanner;
public class Main {

    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Pacientes[] pacientes = new Pacientes[2];

        for (int i = 0; i < pacientes.length; i++) {

            Pacientes p = new Pacientes();

            p.Nome = JOptionPane.showInputDialog(null, "Digite seu nome:");

            p.Idade = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite sua idade " + p.Nome));

            p.Sexo = JOptionPane.showInputDialog(null, "Digie H/M para seu sexo: ").charAt(0);

            p.Altura = Double.parseDouble(JOptionPane.showInputDialog(null, "Digite sua altura " + p.Nome));

            pacientes[i] = p;

        }

        int  total= pacientes.length ;
        int Qtd18a25 = 0;
        int TotalHomens = 0;
        int TotalIdadeHomens = 0;
        int MediaIdadeHomens = 0;
        int TotalMulheres = 0;
        String NomeMaisvelho;
        String MulhermaisBaixa;

        for (int i = 0; i < pacientes.length; i++) {
            Pacientes p = pacientes[i];

            if (p.Idade >= 18 && p.Idade <= 25) {
                Qtd18a25++;
            }

            if (p.Sexo == 'H') {
                TotalIdadeHomens +=  p.Idade;
                TotalHomens++;
            }

            if (p.Sexo == 'M' && p.Altura >= 1.60 && p.Altura <= 1.70) {
                TotalMulheres++;
            }

        }

        double Media = (double) TotalIdadeHomens / TotalHomens;

        JOptionPane.showMessageDialog(null,
                "A quantidade de pacientes é: " + total +
                        "\nTotal de Idade entre 18 a 25: " + Qtd18a25 +
                        "\nA média de idade dos homens: " + Media +
                        "\nQuantidade de mulheres com 1.60 a 1.70: " + TotalMulheres);
    }
}