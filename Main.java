public class Main {
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();

        System.out.println("=== ÁRVORE AVL ===\n");

        int[] values = {30, 20, 10, 40, 50, 25};

        System.out.println("Inserindo: ");
        for (int i = 0; i < values.length; i++) {
            tree.insert(values[i]);
            System.out.print(values[i] + (i < values.length - 1 ? ", " : "\n\n"));
        }

        System.out.println("Estrutura da árvore: ");
        tree.showTree();

        System.out.println("Árvore em ordem:");
        for (int val : tree.inOrder()) {
            System.out.print(val + " ");
        }
        System.out.println("\n");

        System.out.println("Pesquisando 25:");
        System.out.println(tree.contains(25) ? "Encontrado!\n" : "Não encontrado!\n");

        System.out.println("Removendo 20...\n");
        tree.remove(20);

        System.out.println("Árvore em ordem:");
        for (int val : tree.inOrder()) {
            System.out.print(val + " ");
        }
        System.out.println("\n");

        System.out.println("Pesquisando 20:");
        System.out.println(tree.contains(20) ? "Encontrado!" : "Não encontrado!");
    }
}