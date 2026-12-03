import java.util.Comparator;

public class AVL<K, V> extends ABB<K, V> {

    public AVL() {
        super();
    }

    public AVL(Comparator<K> comparador) {
        super(comparador);
    }


    @Override
    protected No<K,V> inserir(No<K, V> raizArvore, K chave, V item) {

        return balancear(super.inserir(raizArvore, chave, item));
    }

    @Override
    protected No<K,V> remover(No<K,V> raizArvore, K chave){

        return balancear(super.remover(raizArvore, chave));
    }

    @Override
    protected No<K, V> removerNoAntecessor(No<K, V> itemRetirar, No<K, V> raizArvore) {
    	
        return balancear(super.removerNoAntecessor(itemRetirar, raizArvore));
    }
    
    private No<K, V> balancear(No<K,V> raizArvore) {
        int fb;
        int fbFilho;

        if (raizArvore != null) {

            fb = raizArvore.getFatorBalanceamento();
            
                if(fb == 2) {
                    fbFilho = raizArvore.getEsquerda().getFatorBalanceamento();

                    if(fbFilho == -1 ){
                        // rotação dupla
                        raizArvore.setEsquerda(rotacionarEsquerda(raizArvore.getEsquerda()));
                    }
                    raizArvore = rotacionarDireita(raizArvore);
                }

                else if(fb == -2) {
                    fbFilho = raizArvore.getDireita().getFatorBalanceamento();

                    if(fbFilho == 1){
                        // rotação dupla
                        raizArvore.setDireita(rotacionarDireita(raizArvore.getDireita()));
                    }
                    raizArvore = rotacionarEsquerda(raizArvore);
                }

                else {
                    raizArvore.setAltura();
                }

            }
            return raizArvore;
        }

    private No<K, V> rotacionarDireita(No<K, V> p){
        
        No<K, V> u;
        No<K, V> filhoDireitaU;

        u = p.getEsquerda();
        filhoDireitaU = u.getDireita();

        p.setEsquerda(filhoDireitaU);
        u.setDireita(p);
        
        p.setAltura();
        u.setAltura();

        return u;
    }

    private No<K, V> rotacionarEsquerda(No<K, V> p) {

        No<K, V> z;
        No<K, V> filhoEsquerdaZ;

        z = p.getDireita();
        filhoEsquerdaZ = z.getEsquerda();

        p.setDireita(filhoEsquerdaZ);
        z.setEsquerda(p);

        p.setAltura();
        z.setAltura();

        return z;
    }
}
