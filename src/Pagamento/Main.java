package Pagamento;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Scanner para entrar na condicional Switch, para nao misturar todas as instaciações das classes
        Scanner sc = new Scanner(System.in);
        int opcao = sc.nextInt();

        //Instanciando a classe sistemaBancario
        SistemaBancario banco = new SistemaBancario();

        //Aqui estamos realizando polimorfismo de pagamento de 3 classes diferentes
        Pagamento pix = new PagamentoPix(100.00);
        Pagamento boleto = new  PagamentoBoleto(100.00);
        Pagamento cartao = new PagamentoCartao(100.00);

        //Switch para separar e ser chamado de modo iterativo
        switch (opcao){
            case 1: banco.processarPagamento(pix);
            break;
            case 2: banco.processarPagamento(boleto);
            break;
            case 3: banco.processarPagamento(cartao);
            break;
            default:
                break;
        }

//        banco.processarPagamento(pix);
//        banco.processarPagamento(boleto);
//        banco.processarPagamento(cartao);

    }
}