package Pagamento;

import java.util.Scanner;

public class PagamentoCartao extends Pagamento{
    Scanner sc = new Scanner(System.in);

    double saldo;

    public PagamentoCartao(double valor){
        super(valor);
    }

    @Override
    public void efetuarPagamento() {
        System.out.println("Digite o saldo do Cartão: ");
        this.saldo = sc.nextDouble();
        System.out.println("Saldo Disponivel "+saldo);

        System.out.println("Por gentileza insire ou aproxime o cartão");
        if (saldo < valor){
            System.out.println("Saldo insuficiente");
        } else {
            confirmarPagamento();
        }

    }
}
