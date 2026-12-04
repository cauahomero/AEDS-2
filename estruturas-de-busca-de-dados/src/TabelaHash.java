import java.util.NoSuchElementException;

public class TabelaHash<K,V> implements IMapeamento<K,V> {

    private Lista<Entrada<K,V>>[] tabelaHash;
    private int capacidade;

    @SuppressWarnings("unchecked")
    public TabelaHash(int capacidade) {
        if(capacidade < 1) {
            throw new IllegalArgumentException("A capacidade da tabela hash não pode ser menor que 1");
        }
        this.capacidade = capacidade;
        tabelaHash = (Lista<Entrada<K,V>>[]) new Lista[capacidade];
        
        for (int i = 0; i < capacidade; i++){
            tabelaHash[i] = new Lista<>();
        }
    }

    private int funcaoHash(K chave) {
        return Math.abs(chave.hashCode() % capacidade);
    }

    @Override
    public int inserir(K chave, V item) {
        int posicao = funcaoHash(chave);

        Entrada<K,V> entrada = new Entrada<>(chave, item);

        try {
            tabelaHash[posicao].pesquisar(entrada);
            throw new IllegalArgumentException("Já tem um desse ai");
        } catch(NoSuchElementException e) {
            tabelaHash[posicao].inserirFinal(entrada);
            return posicao;
        }
    }

    @Override
    public V pesquisar(K chave) {
        int posicao = funcaoHash(chave);

        Entrada<K,V> procurado = new Entrada<>(chave, null);

        procurado = tabelaHash[posicao].pesquisar(procurado);
        return procurado.getValor();
    }

    @Override
    public V remover(K chave) {
        int posicao = funcaoHash(chave);

        Entrada<K,V> excluido = new Entrada<>(chave, null);

        excluido = tabelaHash[posicao].remover(excluido);
        return excluido.getValor();
        
    }

    @Override
    public int tamanho() {
        int tamanho = 0;

        for (Lista<Entrada<K,V>> lista : tabelaHash) {
            tamanho += lista.tamanho();
        }
        return tamanho;
    }
    
    @Override
    public String toString() {
        return percorrer();
    }
    
    @Override
    public String percorrer() {
        String conteudo = "Tabela com " + capacidade + " posições e " + tamanho() + " itens\n";
        
        for (int i = 0; i < capacidade; i++){
            conteudo += "Posição[" + i + "]: ";

            if (tabelaHash[i].vazia()){
                conteudo += "vazia\n";
            }else
                conteudo += tabelaHash[i].toString() + "\n";
        }
        return conteudo;
    }
    
}
