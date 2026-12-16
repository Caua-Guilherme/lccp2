package Atividade12;

import java.text.DecimalFormat;

public class ContaEspecial extends Conta {
    private String cpfTitular;
    private String numConta;
    private String numAgencia;
    private double saldoInicial;
    private double creditoInicial;

    public ContaEspecial(String cpfTitular, String numConta, String numAgencia, double saldoInicial, double creditoInicial) {
        this.cpfTitular = cpfTitular;
        this.numConta = numConta;
        this.numAgencia = numAgencia;
        this.saldoInicial = saldoInicial;
        this.creditoInicial = creditoInicial;
    }
    public double getSaldoDisponivel(double saldoInicial, double creditoInicial) {
        Double SaldoDisponivel = saldoInicial + creditoInicial;
        return SaldoDisponivel;
    }

}
