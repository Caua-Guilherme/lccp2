package atividadeAyla;

import java.util.ArrayList;

public class atividade07 {  private String nome;
    private String cnpj;
    private ArrayList<Conta> contas;
    public BancoList(String nome, String cnpj, ArrayList<Conta> contas) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.contas = contas;
    }

    public double consultarSaldoDeConta(String numConta, String numAgencia) { double saldo = 0;
        for (Conta c: this.contas) {
            if(c.getNumeroConta().equals(numConta) && c.getNumeroAgencia().equals(numAgencia)) {
                saldo = c.getSaldo();
                break;
            }
        }
        return saldo;
    }
    public ArrayList<Conta> pesquisarContasComSaldoNegativo() {
        ArrayList<Conta> negativas = new ArrayList<>();
        for (Conta c : this.contas) {
            if (c.getSaldo() < 0.0) {
                negativas.add(c);
            }
        }
        return negativas;
    }
}




