import java.util.ArrayList;
//import java.util.Collection;
import java.util.Collections;
//import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Serie serie1 = new Serie("Lost", 2003);
        Filme filme1 = new Filme("Ate o ultimo homem", 2018, "machel");
        Serie serie2 = new Serie("Avatar", 2005);
        Filme filme2 = new Filme("O limite do amanha", 2016, "ricardo");

        ArrayList<Titulo> listaTitulos = new ArrayList<>();

        //Comparator<Titulo> porNome = Comparator.comparing(Titulo::getNome);

        listaTitulos.add(filme1);
        listaTitulos.add(filme2);
        listaTitulos.add(serie1);
        listaTitulos.add(serie2);

        //listaTitulos.sort(porNome);
        Collections.sort(listaTitulos);
        listaTitulos.forEach(System.out::println);

        ArrayList<Integer> listaInteiros = new ArrayList<>();

        listaInteiros.add(4);
        listaInteiros.add(5);
        listaInteiros.add(3);
        listaInteiros.add(1);
        listaInteiros.add(2);

        Collections.sort(listaInteiros);
        
        listaInteiros.forEach(System.out::println);


        
    }
}
