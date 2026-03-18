import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Notebook", 3500));
        produtos.add(new Produto("Mouse", 250));
        produtos.add(new Produto("Teclado", 300));
        produtos.add(new Produto("Monitor", 800));
        produtos.add(new Produto("Fonte", 600));
        produtos.add(new Produto("HD", 450));
        produtos.add(new Produto("Desktop", 7820));

        ListaUtil.ordenarExibir(produtos);

    }
}
