// Por Lucas Souza e Iuri Monteiro
// Atividade 1 - ADO

import java.util.Scanner;

public class Atividade1ADO {

    static Scanner leia = new Scanner(System.in);
    static double descontoUm = 0.20;
    static double descontoDois = 0.15;

    static void ProdutoUm() {
        String modelo = "Produto 1";
        double valor = 300;
        double valor_total;

        if (valor >= 300) {
            valor_total = valor * (1 - descontoUm);
        } else if (valor < 300) {
            valor_total = valor * (1 - descontoDois);
        } else {
            valor_total = valor;
        }

        System.out.printf(
            "Modelo: %s | Valor: %.2f\nDesconto: 20%% | Valor Total: %.2f\n",
            modelo, valor, valor_total
        );
    }

    static void ProdutoDois() {
        String modelo = "Produto 2";
        double valor = 150;
        double valor_total;

        if (valor >= 300) {
            valor_total = valor * (1 - descontoUm);
        } else if (valor < 300) {
            valor_total = valor * (1 - descontoDois);
        } else {
            valor_total = valor;
        }

        System.out.printf(
            "Modelo: %s | Valor: %.2f\nDesconto: 15%% | Valor Total: %.2f\n",
            modelo, valor, valor_total
        );
    }

    static void ProdutoTres() {
        String modelo = "Produto 3";
        double valor = 100;
        double valor_total;

        if (valor >= 300) {
            valor_total = valor * (1 - descontoUm);
        } else if (valor < 300) {
            valor_total = valor * (1 - descontoDois);
        } else {
            valor_total = valor;
        }

        System.out.printf(
            "Modelo: %s | Valor: %.2f\nDesconto: 10%% | Valor Total: %.2f\n",
            modelo, valor, valor_total
        );
    }

    public static void main(String[] args) {

        System.out.println("==== PRODUTOS ====");
        System.out.println("1 - Produto Um (R$300,00)");
        System.out.println("2 - Produto Dois (R$150,00)");
        System.out.println("3 - Produto Tres (R$100,00)");
        System.out.println("0 - Sair da Loja");

        int escolha = leia.nextInt();

        while (escolha < 0 || escolha > 3) {
            System.out.println("Opção inválida! Tente novamente:");
            escolha = leia.nextInt();
        }

        switch (escolha) {
            case 1:
                System.out.println("Você selecionou o Produto Um!");
                ProdutoUm();
                break;

            case 2:
                System.out.println("Você selecionou o Produto Dois!");
                ProdutoDois();
                break;

            case 3:
                System.out.println("Você selecionou o Produto Tres!");
                ProdutoTres();
                break;

            default:
                System.out.println("Saindo da loja...");
                break;
        }
    }
}