public class Main {
    public static void main(String[] args) {
        Arrays meuGerenciador = new Arrays();

        Pet pet1 = new Pet("Mel", "Srd", 13.1f);
        Pet pet2 = new Pet("Mel", "Srd", 15.2f);
        Pet pet3 = new Pet("Mel", "Srd", 15.2f);
        Pet pet4 = new Pet("Mel", "Srd", 15.2f);
        Pet pet5 = new Pet("Mel", "Srd", 15.2f);
        Pet pet6 = new Pet("Mel", "Srd", 15.2f);


        // Chamadas dos Métodos
        meuGerenciador.inserir(pet1);
        meuGerenciador.inserir(pet2);
        meuGerenciador.inserir(pet3);
        meuGerenciador.inserir(pet4);
        meuGerenciador.inserir(pet5);
        meuGerenciador.inserir(pet6);


        System.out.println("Lista de Pets:");
        meuGerenciador.exibir();

        // Teste de pesquisa
        int pos = meuGerenciador.pesquisar(4);

        if (pos != -1) {
            System.out.println("Encontrado na posição: " + pos);
        } else {
            System.out.println("Não encontrado.");
        }
    }
}