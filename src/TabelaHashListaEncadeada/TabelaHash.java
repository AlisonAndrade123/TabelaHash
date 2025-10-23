package TabelaHashListaEncadeada;

import java.util.LinkedList;


public class TabelaHash {
    private int tamanho = 10;
    private LinkedList[] tabela = new LinkedList[tamanho];


    public TabelaHash(){
        for (int i = 0; i < tamanho; i++){
            tabela[i] = new LinkedList<>();
        }
    }


    private int funcaoHash(int matricula){
        return matricula % tamanho;
    }


    public void inserir (int matricula, String nome){
        int posicao = funcaoHash(matricula);
        Aluno novo = new Aluno(matricula, nome);
        tabela[posicao].add(novo);
    }


    public String pegarValor(int matricula){
        int posicao = funcaoHash(matricula);
        LinkedList<Aluno> lista = tabela[posicao];


        for (Aluno aluno : lista){
            if (aluno.getMatricula() == matricula){
                return aluno.getNome();
            }
        }
        return null;
    }


    public boolean removerValor(int matricula){
        int posicao = funcaoHash(matricula);
        LinkedList<Aluno> lista = tabela[posicao];
        return lista.removeIf(aluno -> aluno.getMatricula() == matricula);
    }
    public void imprimirTabela() {
        System.out.println("\n--- Tabela Hash ---");
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Índice " + i + ": " + tabela[i]);
        }
        System.out.println("-------------------");
    }
}
