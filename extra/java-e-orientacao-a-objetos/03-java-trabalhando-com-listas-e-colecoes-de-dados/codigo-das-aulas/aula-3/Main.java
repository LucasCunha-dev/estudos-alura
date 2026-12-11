import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Aluno> alunos = new ArrayList<>();
        alunos.add(new Aluno("Carla", 22, 7.0));
        alunos.add(new Aluno("Ana", 20, 8.5));
        alunos.add(new Aluno("Elisa", 19, 9.5));
        alunos.add(new Aluno("Bruno", 17, 9.5));
        alunos.add(new Aluno("Diego", 18, 8.5));

        // Comparators reutilizáveis
        Comparator<Aluno> porNota = Comparator.comparingDouble(Aluno::getNota);
        Comparator<Aluno> porIdade = Comparator.comparingInt(Aluno::getIdade);
        Comparator<Aluno> porNome = Comparator.comparing(Aluno::getNome);

        System.out.println("=== 1. Maior nota ===");
        System.out.println(Collections.max(alunos, porNota));

        System.out.println("=== 2. Menor nota ===");
        System.out.println(Collections.min(alunos, porNota));

        System.out.println("=== 3. Mais novo ===");
        System.out.println(Collections.min(alunos, porIdade));

        System.out.println("=== 4. Ordem alfabética ===");
        alunos.sort(porNome);
        alunos.forEach(System.out::println);

        System.out.println("=== 5. Nota, da maior para a menor ===");
        alunos.sort(porNota.reversed());
        alunos.forEach(System.out::println);

        System.out.println("=== 6. Nota decrescente; no empate, o mais novo primeiro ===");
        alunos.sort(porNota.reversed().thenComparing(porIdade));
        alunos.forEach(System.out::println);
    }
}
