package Pagamento;
import java.util.Scanner;
public class PagamentoBoleto extends Pagamento{
    Scanner sc = new Scanner(System.in);
    public int parcela;
    public PagamentoBoleto(double valor){
        super(valor);
    }

    @Override
    public void efetuarPagamento(){
        System.out.println("Quantas parcelas vai querer seu boleto ? ");
        parcela = sc.nextInt();
        if(parcela<=1 || parcela <= 6){
            System.out.println("Juros de 10% diluido no boleto");
        } else{
            System.out.println("Juros de 15% diluido no boleto");
        }
        System.out.println("Financiamento feito com sucesso !");
    }
    }
