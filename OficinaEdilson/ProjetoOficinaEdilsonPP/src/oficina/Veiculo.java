package oficina;

public class Veiculo {
    private String modelo;
    private String placa;
    private int ano;
    private String cor;
    private Cliente dono;

    public Veiculo(String modelo, String placa, int ano, String cor, Cliente dono) {
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
        this.cor = cor;
        this.dono = dono;
    }

    public Cliente getDono() {
        return dono;
    }

    @Override
    public String toString() {
        return "Veículo: " + modelo + " | Placa: " + placa + " | Ano: " + ano + " | Cor: " + cor + " | Dono: " + dono.getNome();
    }
}

