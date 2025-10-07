package ex01.models;

public class Caixa {
    private Pagamento pagamento;

    public Caixa(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public void pagar() {
        pagamento.pagar(); // chama o método da interface (Pix ou Débito)
    }
}
