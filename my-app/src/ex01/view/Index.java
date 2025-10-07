package ex01.view;

import java.util.Scanner;

import ex01.models.Caixa;
import ex01.models.Debito;
import ex01.models.Pagamento;
import ex01.models.Pix;

public class Index {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Caixa, escolha o metodo de pagamento");

        System.out.println("1 - PIX");
        System.out.println("2 - DÉBITO");
        String resposta = input.nextLine();

        while (!resposta.equals("1") && !resposta.equals("2")) {
            System.out.println("Opção invalida tente novamente");
            System.out.println("1 - PIX");
            System.out.println("2 - DÉBITO");
            resposta = input.nextLine();// guarda a resposta do usuario
        }
        Pagamento pagamentoEscolhido;// serve para instanciar o objeto de acordo com a resposta

        if (resposta.equals("1")) {
            pagamentoEscolhido = new Pix();
        } else {
            pagamentoEscolhido = new Debito();
        }

        // Injeta no caixa
        Caixa caixa = new Caixa(pagamentoEscolhido);

        // Executa o pagamento
        caixa.pagar();

        input.close();
    }
}
