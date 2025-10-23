package TabelaHashListaEncadeada;

public class Teste {

    public static void main(String[] args) {
        TabelaHash tabelaAlunos = new TabelaHash();


        System.out.println("--- Inserindo Alunos ---");
        tabelaAlunos.inserir(101, "Alison");    // Hash -> 1
        tabelaAlunos.inserir(205, "Roberto");   // Hash -> 5
        tabelaAlunos.inserir(301, "Carlos");  // Hash -> 1 (Colisão)
        tabelaAlunos.inserir(402, "Daniela"); // Hash -> 2


        tabelaAlunos.imprimirTabela();


        System.out.println("\n--- Buscando Alunos ---");
        System.out.println("Busca por 301 (Carlos): " + tabelaAlunos.pegarValor(301));
        System.out.println("Busca por 205 (Roberto): " + tabelaAlunos.pegarValor(205));
        System.out.println("Busca por 999 (Não existe): " + tabelaAlunos.pegarValor(999));


        System.out.println("\n--- Removendo Alunos ---");
        System.out.println("Removendo matrícula 301 (Carlos)... " + tabelaAlunos.removerValor(301));
        System.out.println("Tentando remover 999 de novo... " + tabelaAlunos.removerValor(999));


        tabelaAlunos.imprimirTabela();


        System.out.println("Busca por 301 após remoção: " + tabelaAlunos.pegarValor(301));
    }
}

