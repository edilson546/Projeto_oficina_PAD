package oficina;

import java.util.ArrayList;
import java.util.Date;

public class OrdemServico {
    private Cliente cliente;
    private Veiculo veiculo;
    private ArrayList<Servico> servicos;
    private Date data;

    public OrdemServico(Cliente cliente, Veiculo veiculo) {
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.servicos = new ArrayList<Servico>();
        this.data = new Date();
    }

    public void adicionarServico(Servico s) {
        servicos.add(s);
    }

    public double calcularTotal() {
        double total = 0;
        for (Servico s : servicos) {
            total += s.getPreco();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Ordem de Serviço\nCliente: " + cliente.getNome() +
               "\nVeículo: " + veiculo.toString() +
               "\nServiços: " + servicos +
               "\nData: " + data +
               "\nTotal: R$ " + calcularTotal();
    }
}

