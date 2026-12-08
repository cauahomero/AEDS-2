import java.util.Comparator;
import java.util.NoSuchElementException;

public class ABB<K, V> implements IMapeamento<K, V> {

    private No<K, V> raiz;
    private Comparator<K> comparador;
    private int tamanho;

    public ABB() {
        init(null);
    }
    
    public ABB(Comparator<K> comparador) {
        init(comparador);
    }
    
    @SuppressWarnings("unchecked")  
    private void init(Comparator<K> comparador) {
        raiz = null;
        tamanho = 0;
		if (comparador == null) {
			comparador = (Comparator<K>) Comparator.naturalOrder();
		}
		this.comparador = comparador;
    }

    @Override
    public int inserir(K chave, V item) {
        this.raiz = inserir(this.raiz,chave, item);
        tamanho++;

        return tamanho;
    }

    protected No<K, V> inserir(No<K,V> raizArvore, K chave, V item) {
        int comparacao;

        if (raizArvore == null) {
            raizArvore = new No<>(chave, item);
        } else {
            comparacao = comparador.compare(chave, raizArvore.getChave());
            
            if(comparacao < 0){
                raizArvore.setEsquerda(inserir(raizArvore.getEsquerda(), chave, item));   
            }

            else if(comparacao > 0){
                raizArvore.setDireita(inserir(raizArvore.getDireita(), chave, item));
            }
            else
                throw new RuntimeException("Já tem esse ai já");
        }

        return raizArvore;
    }

    
    @Override
    public V remover(K chave) {
        V item = pesquisar(chave);
        
        this.raiz = remover(this.raiz, chave);
        tamanho--;
        
        return item;
    }
    
    protected No<K, V> remover(No<K, V> raizArvore, K chave) {
        int comparacao;
        
        if (raizArvore == null) {
            throw new NoSuchElementException("Ta vazio da pra tirar nada nao.");
        }
        
        comparacao = comparador.compare(chave, raizArvore.getChave());

        if(comparacao == 0) {

            if(raizArvore.getDireita() == null){
                raizArvore = raizArvore.getEsquerda();
            }

            else if(raizArvore.getEsquerda() == null){
                raizArvore = raizArvore.getDireita();
            }
            else {
                raizArvore.setEsquerda(removerNoAntecessor(raizArvore, raizArvore.getEsquerda()));
            }
        }

        else if(comparacao < 0) {
          raizArvore.setEsquerda(remover(raizArvore.getEsquerda(), chave));  
        }

        else {
            raizArvore.setDireita(remover(raizArvore.getDireita(), chave));
        }

        return raizArvore;
    }

    protected No<K, V> removerNoAntecessor(No<K, V> removido, No<K, V> raizArvore){
        if(raizArvore.getDireita() != null) {
            raizArvore.setDireita(removerNoAntecessor(raizArvore, raizArvore.getDireita()));
        } else {
            removido.setChave(raizArvore.getChave());
            removido.setItem(raizArvore.getItem());

            raizArvore = raizArvore.getEsquerda();
        }

        return raizArvore;
    }

    @Override
    public V pesquisar(K chave) {
        return pesquisar(this.raiz, chave);       
    }

    private V pesquisar(No<K, V> raizAtual, K procurado){

        int comparacao;
        if(raizAtual == null){
            throw new NoSuchElementException("Não tem esse trem aqui");
        }

        comparacao = comparador.compare(procurado, raizAtual.getChave());

        if(comparacao == 0) {
            return raizAtual.getItem();
        } else if(comparacao < 0) {
            return pesquisar(raizAtual.getEsquerda(), procurado);
        } else {
            return pesquisar(raizAtual.getDireita(), procurado);
        }
    }

    public String caminhamentoEmOrdem(){
        if(vazia()) {
            throw new IllegalStateException("Vazia, nada pra percorrer");
        }
        return caminhamentoEmOrdem(raiz);
    }

    private String caminhamentoEmOrdem(No<K, V> raizArvore) {
        if(raizArvore != null){
            String resposta = caminhamentoEmOrdem(raizArvore.getEsquerda());
            resposta += raizArvore.getItem();
            resposta += caminhamentoEmOrdem(raizArvore.getDireita());
            
            return resposta;
        } else {
            return "";
        }
    }

    /** Atividadezinha de caminhamentos e afins */
    // Raiz -> Esquerda -> Direita
    public String caminhamentoPreOrdem(){
        if(vazia()){
            throw new IllegalStateException("Arvere vazia");
        }

        return caminhamentoPreOrdem(raiz);
    }

    private String caminhamentoPreOrdem(No<K,V> raizArvore){
        if(raizArvore != null){
            String resposta = raizArvore.getItem().toString();
            resposta += caminhamentoPreOrdem(raizArvore.getEsquerda());
            resposta += caminhamentoPreOrdem(raizArvore.getDireita());
            
            return resposta;
        } else {
            return " ";
        }
    }

    // Esquerda -> Direita -> Raiz
    public String caminhamentoPosOrdem(){
        if(vazia()){
            throw new IllegalStateException("Vazia num dá");
        }

        return caminhamentoPosOrdem(raiz);
    }

    private String caminhamentoPosOrdem(No<K,V> raizArvore) {
        if(raizArvore != null) {
            String resposta = caminhamentoPosOrdem(raizArvore.getEsquerda());
            resposta += caminhamentoPosOrdem(raizArvore.getDireita());
            resposta += raizArvore.getItem().toString();

            return resposta;
        } else {
            return "";
        }
    }

    // Direita -> Raiz -> Esquerda
    public String caminhamentoDecrescente(){
        if(vazia()){
            throw new IllegalStateException("Vazia num dá");
        }

        return caminhamentoDecrescente(raiz);
    }

    private String caminhamentoDecrescente(No<K,V> raizArvore){
        if(raizArvore != null){
            String resposta = caminhamentoDecrescente(raizArvore.getDireita());
            resposta += raizArvore.getItem().toString();
            resposta += caminhamentoDecrescente(raizArvore.getEsquerda());

            return resposta;
        } else {
            return "";
        }
    }

    public int contarNos(){
        if(vazia()){
            return 0;
        }
        return contarNos(raiz);
    }

    private int contarNos(No<K,V> raizArvore){
        if(raizArvore != null){
            int soma = 1;
            soma += contarNos(raizArvore.getEsquerda());
            soma += contarNos(raizArvore.getDireita());
            
            return soma;
        } else {
            return 0;
        }
    }

    public boolean verificarEstrita(){
        return verificarEstrita(raiz);
    }

    private boolean verificarEstrita(No<K,V> raizArvore){
        if(raizArvore != null) {
            boolean a = raizArvore.getEsquerda() != null;
            boolean b = raizArvore.getDireita() != null;

            if (a != b){
                return false;
            }

            boolean resposta = verificarEstrita(raizArvore.getEsquerda());
            resposta = resposta && verificarEstrita(raizArvore.getDireita());

            return resposta;
        } else {
            return true;
        }
    }

    public V obterMenor(){
        if(vazia()){
            throw new IllegalStateException("Vazia num dá");
        }

        return obterMenor(raiz);
    }

    private V obterMenor(No<K,V> raizArvore){
        if(raizArvore.getEsquerda() != null){
            return obterMenor(raizArvore.getEsquerda());
        } else {
            return raizArvore.getItem();
        }
    }
    @Override
    public String percorrer() {
        return caminhamentoEmOrdem();
    }
    
    public Boolean vazia() {
        return (this.raiz == null);
    }

    @Override 
    public String toString(){
    	return percorrer();
    }

    @Override
    public int tamanho() {
        return tamanho;
    }
}
