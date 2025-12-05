package principal;

import clientes.Cliente;
import contas.Conta;
import filmes.Filme;

public class Principal {
    public static void main(String[] args) {

        Filme[] filmes = {
                new Filme("Vingadores", 4.0),
                new Filme("Avatar", 5.0),
                new Filme("Matrix", 3.0),
                new Filme("John Wick", 4.5),
                new Filme("Shrek", 2.5),
                new Filme("Star Wars", 5.0),
                new Filme("Harry Potter", 4.0),
                new Filme("Batman", 3.5),
                new Filme("Coringa", 4.0),
                new Filme("Deadpool", 3.0)
        };

        Cliente c1 = new Cliente("Hugo", 22, "111.111.111-11");
        Cliente c2 = new Cliente("Marcos", 30, "222.222.222-22");
        Cliente c3 = new Cliente("Ana", 28, "333.333.333-33");

        Conta conta1 = new Conta(c1);
        Conta conta2 = new Conta(c2);
        Conta conta3 = new Conta(c3);

        conta1.locarFilmes(new Filme[]{ filmes[0], filmes[2], filmes[5] });
        conta1.locarFilmes(new Filme[]{ filmes[3], filmes[7] });

        conta2.locarFilmes(new Filme[]{ filmes[1], filmes[4] });
        conta2.locarFilmes(new Filme[]{ filmes[6] });

        conta3.locarFilmes(new Filme[]{ filmes[8], filmes[9], filmes[0] });
        conta3.locarFilmes(new Filme[]{ filmes[1] });

        System.out.println(conta1.extratoHistorico());
        System.out.println(conta2.extratoHistorico());
        System.out.println(conta3.extratoHistorico());
    }
}
