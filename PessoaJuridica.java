package aula5;

public class PessoaJuridica extends Funcionario {
    private double valorBruto;
    private double imposto;

    public PessoaJuridica(long id, String nome, String telefone, int matricula, String endereco, double valorBruto, double imposto) {
        super(id, nome, telefone, matricula, endereco);
        this.valorBruto = valorBruto;
        this.imposto = imposto;
    }

    public double calculaSalario() {
        return valorBruto - imposto;
    }
}
