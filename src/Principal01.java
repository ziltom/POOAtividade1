import java.util.Scanner;
public class Principal01 {
    public static void main(String[] args) {
        Scanner prompt = new Scanner (System.in);

        Pessoa p = new Pessoa();

        System.out.println("Qual seu nome?");
        p.nome=prompt.nextLine();

        System.out.println("Em qual ano você nasceu?");
        p.anoDeNascimento=prompt.nextShort();

        System.out.println("Qual sua altura?");
        p.altura = prompt.nextFloat();

        System.out.println("Qual seu peso?");
        p.peso = prompt.nextByte();

       p.mostrar();



    }
}
