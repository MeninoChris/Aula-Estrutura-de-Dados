public class Arrays {
    private Pet[] lista = new Pet[3];
    private int contador = 0;


    public int pesquisar(int id) {
        for (int i = 0; i < contador; i++) {
            if (lista[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Insere um objeto do tipo Pet no array lista.
     * @param pet Pet
     */
    public void inserir(Pet pet) {
        if (contador == lista.length) {
            lista = alocarNovoArray();
        }
        lista[contador++] = pet;
    }

    /**
     * Exibe todos cadastros armazenados em lista.
     */
    public void exibir() {
        for (int i = 0; i < contador; i++) {
            System.out.println(lista[i]);
        }
    }

    private Pet[] alocarNovoArray() {
        Pet[] novo = new Pet[lista.length + 3];
        System.arraycopy(lista, 0, novo, 0, lista.length);
        return novo;
    }
}