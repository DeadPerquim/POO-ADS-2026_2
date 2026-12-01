package ads.poo;

import ads.poo.produtos.ETipo;
import ads.poo.produtos.Pager;
import ads.poo.produtos.SemFio;
import ads.poo.produtos.Produto;

import java.util.ArrayList;

public class App {
    ArrayList<Produto> produtos = new ArrayList<>();

    public static void main(String[] args) {
        Produto telefoneSemFio = new SemFio(1,"123", 2.5, 14.2, 5.2, 0.5, ETipo.BOTAO,2.4,30,200);
        Produto pager = new Pager(2, "456", 4, 3, 2.5, 3, 5);

        System.out.println(telefoneSemFio);
        System.out.println(pager);

    }
}
