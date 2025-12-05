package contas;

import clientes.Cliente;
import filmes.Filme;
import locacoes.Locacao;

import java.util.ArrayList;
import java.util.Date;

public class Conta {

    private Cliente cliente;
    private double saldoDevedor;
    private ArrayList<Locacao> historicoLocacao;

    public Conta(Cliente cliente) {
        this.cliente = cliente;
        this.saldoDevedor = 0;
        this.historicoLocacao = new ArrayList<>();
    }

    public void locarFilmes(Filme[] filmes) {
        Locacao loc = new Locacao(new Date());
        for (Filme f : filmes) {
            if (f != null) loc.addFilme(f);
        }
        saldoDevedor += loc.getValorTotalApagar();
        historicoLocacao.add(loc);
    }

    public void pagarDebito(double valor) {
        saldoDevedor -= valor;
        if (saldoDevedor < 0) saldoDevedor = 0;
    }

    public String extratoHistorico() {
        StringBuilder sb = new StringBuilder();
        sb.append(".:: Histórico de Locações de ").append(cliente.getNome()).append(" ::.\n");

        for (Locacao l : historicoLocacao) {
            sb.append(l.getDataLocacao()).append(" ");
            for (Filme f : l.getListaFilmes()) {
                sb.append(f.getNome()).append(", ");
            }
            sb.append("Valor: ").append(l.getValorTotalApagar()).append("\n");
        }
        sb.append("Saldo Devedor: R$ ").append(saldoDevedor).append("\n");
        return sb.toString();
    }
}
