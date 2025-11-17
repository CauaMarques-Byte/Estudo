package Pagamento;

import java.util.Scanner;
//criamos uma herança da classe pai Pagamento
public class PagamentoPix extends Pagamento{
    Scanner sc = new Scanner(System.in);
//crio uma variavel para ter um saldo
    double saldo;
//Sou obrigado a chamar o construtor da classe Pagamento
    public PagamentoPix(double valor) {
        super(valor);
    }
/*sou obrigado a criar a classe abstrata de Pagamento chamada efetuarPagamento() e aqui faço uma
 sobrecarga para alterar a função do metodo para um que eu precise */
    @Override
    public void efetuarPagamento() {
        System.out.println("Digite o saldo do Pix: ");
        this.saldo = sc.nextDouble();
        System.out.println("Saldo Disponivel "+saldo);

        if (saldo < valor){
            System.out.println("Saldo insuficiente");
        } else {
            System.out.println("Escaneie o QRcode");
            confirmarPagamento();
        }
    }
}
