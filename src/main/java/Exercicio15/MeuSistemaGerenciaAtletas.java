package Exercicio15;

import java.util.ArrayList;
import java.util.List;
import Telefone;
import Atleta;

public class MeuSistemaGerenciaAtletas implements SistemaGerenciaDeAtletas {

    private List<Atleta> atletas;

    public MeuSistemaGerenciaAtletas(){
        this.atletas = new ArrayList<>();
    }
    public boolean cadastrarTelefoneAtleta(String codigoAtleta, Telefone tel) {
        for (Atleta a: this.atletas){
            if (a.getCodigo().equals(codigoAtleta)){
                a.cadastraTelefone(tel);
                return true;
            }
        }
        return false;
        public void cadastrarAtleta(String codigoAtleta, int idade, List<Telefone> telefones) {

        }
        public List<Atleta> pesquisarAtletasComIdadeEntre(int idadeInferior, int idadeSuperior) {

        }
}

    @Override
    public void cadastrarAtleta(String codigoAtleta, int idade, List<Telefone> telefones) throws AtletaJaExisteException {
        Atleta atleta = new Exercicio15.Atleta(codigoAtleta,idade,telefones);
        for(Atleta a: this.atletas){
            //TODO
        }

        this.atletas.add(atleta);

    }

    @Override
    public List<Atleta> pesquisarAtletasComIdadeEntre(int idadeInferior, int idadeSuperior) {
        return List.of();
    }

    public int pesquisarMaiorIdadeDosAtletas(){
       Int maiorIdade = 0;
        for(Atleta i : this.atletas) {
            if(i.getIdade()>maiorIdade){
                maiorIdade = i.getIdade();
            }
        }
        return maiorIdade;
        
            return 0;
        }
        public boolean cadastrarTelefoneDeAtleta(String codigoAtleta, Telefone tel) {
            return false;
        }
        public boolean apagarTelefoneDeAtleta(String codigoAtleta, Telefone tel) {
            return false;
    }//… Outros métodos da classe
}
