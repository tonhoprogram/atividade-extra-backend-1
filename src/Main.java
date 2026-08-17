
import java.util.Scanner;
void main() {

    Scanner leitor = new Scanner(System.in);

    System.out.println("Quantos alunos seram cadastrados?");

    Integer NumeroAlunos = leitor.nextInt();

    Double notaSingularFinal = 0.0;

    String[] nomes = new String[NumeroAlunos];

    Double[] notasAluno = new Double[3];

    Double[] notasFinal = new Double[NumeroAlunos];

    for (int i = 0; i < NumeroAlunos; i++) {
        System.out.println("qual o nome do aluno?");
        leitor.nextLine();
        nomes[i] = leitor.nextLine();
        System.out.println("qual a primeira nota?");
        Double nota1 = leitor.nextDouble();

        System.out.println("qual a segunda nota?");
        Double nota2 = leitor.nextDouble();

        System.out.println("qual a terceira nota?");
        Double nota3 = leitor.nextDouble();
        leitor.nextLine();

        Double media = (nota1 + nota2 + nota3) / 3.0;

        notasFinal[i] = media;

    }
    for (int i = 0; i < NumeroAlunos; i++) {
        System.out.println("aluno " + nomes[i] + " teve a media final de: " + notasFinal[i] );
    }

}
