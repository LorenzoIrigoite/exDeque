public class ArvoreBinaria<T> {

        public class No {
        public T valor;
        public No esquerda;
        public No direita;
        public No paiDeles;

        public No(T valor) {
            this.valor = valor;
            this.esquerda = null;
            this.direita = null;
            this.paiDeles = null;
        }

        public No() {
            this.valor = null;
            this.esquerda = null;
            this.direita = null;
            this.paiDeles = null;
        }
    }

    public No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public int contarNodos(No atual) {
        if (atual == null) {
            return 0;
        }
        int esq = contarNodos(atual.esquerda);
        int dir = contarNodos(atual.direita);
        return 1 + esq + dir;
    }

    public int altura(No atual) {
        if (atual == null) {
            return -1; 
        }
        int altEsquerda = altura(atual.esquerda);
        int altDireita = altura(atual.direita);
        
        if (altEsquerda > altDireita) {
            return altEsquerda + 1;
        } else {
            return altDireita + 1;
        }
    }

    public boolean ehFolha(No nodo) {
        if (nodo == null) {
            return false;
        }
        if (nodo.esquerda == null && nodo.direita == null) {
            return true;
        }
        return false;
    }

    public int contarFolhas(No atual) {
        if (atual == null) {
            return 0;
        }
        if (ehFolha(atual)) {
            return 1;
        }
        int folhasEsq = contarFolhas(atual.esquerda);
        int folhasDir = contarFolhas(atual.direita);
        return folhasEsq + folhasDir;
    }

    public No buscar(No atual, T valor) {
        if (atual == null) {
            return null;
        }
        
        if (atual.valor != null && atual.valor.equals(valor)) {
            return atual;
        }
        
        No aux = buscar(atual.esquerda, valor);
        if (aux != null) {
            return aux;
        }
        
        return buscar(atual.direita, valor);
    }

    public int nivel(No atual, T valor, int nivelAtual) {
        if (atual == null) {
            return -1;
        }
        
        if (atual.valor != null && atual.valor.equals(valor)) {
            return nivelAtual;
        }
        
        int esq = nivel(atual.esquerda, valor, nivelAtual + 1);
        if (esq != -1) {
            return esq;
        }
        
        int dir = nivel(atual.direita, valor, nivelAtual + 1);
        return dir;
    }

    public int grau(No nodo) {
        if (nodo == null) {
            return 0;
        }
        int cont = 0;
        if (nodo.esquerda != null) cont++;
        if (nodo.direita != null) cont++;
        return cont;
    }

    public boolean saoIrmaos(T valorA, T valorB) {
        No nA = buscar(this.raiz, valorA);
        No nB = buscar(this.raiz, valorB);
        
        if (nA == null || nB == null) {
            return false;
        }
        if (nA.paiDeles == null || nB.paiDeles == null) {
            return false;
        }
        
        return nA.paiDeles == nB.paiDeles;
    }

    public boolean ehPropria(No atual) {
        if (atual == null) {
            return true;
        }
        if (ehFolha(atual)) {
            return true;
        }
        if (grau(atual) != 2) {
            return false;
        }
        
        boolean esqPropria = ehPropria(atual.esquerda);
        boolean dirPropria = ehPropria(atual.direita);
        
        return esqPropria && dirPropria;
    }
}