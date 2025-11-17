package Pagamento;

//Para inicializar precisamos especificar que a classe sera abstrata
public abstract class Pagamento {
    //Criamos um atributo protected para que somente as classes filhas possam ser chamados
    protected double valor;
    //Criamos um metodo construtor para chamar o valor
    public Pagamento(double valor){
        this.valor = valor;
    }
    //Criamos um metodo esqueleto, abstract para chamar em outras classes
    public abstract void efetuarPagamento();

    //Criamos um metodo concreto, que contém um corpo, para chamar dentro de outras classes
    public void confirmarPagamento() {
        System.out.println("Pagamento efetuado com sucesso! ");
    }
}
