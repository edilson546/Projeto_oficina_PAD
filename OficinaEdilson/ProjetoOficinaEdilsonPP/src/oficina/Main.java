package oficina;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Veiculo> veiculos = new ArrayList<>();
        ArrayList<Servico> servicos = new ArrayList<>();
        ArrayList<OrdemServico> ordens = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== Oficina Mecânica Gotham ===");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Cadastrar Veículo");
            System.out.println("3 - Cadastrar Serviço");
            System.out.println("4 - Criar Ordem de Serviço");
            System.out.println("5 - Listar Ordens de Serviço");
            System.out.println("6 - Buscar Cliente");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    clientes.add(new Cliente(nome, cpf, telefone));
                    System.out.println("Cliente cadastrado com sucesso!");
                    break;

                case 2:
                    if (clientes.isEmpty()) {
                        System.out.println("Cadastre um cliente antes de cadastrar veículo!");
                        break;
                    }
                    System.out.println("Escolha o cliente (pelo número):");
                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println(i + " - " + clientes.get(i));
                    }
                    int opcaoCliente = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Cor: ");
                    String cor = sc.nextLine();

                    veiculos.add(new Veiculo(modelo, placa, ano, cor, clientes.get(opcaoCliente)));
                    System.out.println("Veículo cadastrado com sucesso!");
                    break;

                case 3:
                    System.out.print("Descrição do serviço: ");
                    String descricao = sc.nextLine();
                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();
                    sc.nextLine();
                    servicos.add(new Servico(descricao, preco));
                    System.out.println("Serviço cadastrado com sucesso!");
                    break;

                case 4:
                    if (clientes.isEmpty() || veiculos.isEmpty() || servicos.isEmpty()) {
                        System.out.println("Cadastre cliente, veículo e serviço antes!");
                        break;
                    }
                    System.out.println("Escolha o cliente (pelo número):");
                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println(i + " - " + clientes.get(i));
                    }
                    int clienteEscolhido = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Escolha o veículo (pelo número):");
                    for (int i = 0; i < veiculos.size(); i++) {
                        System.out.println(i + " - " + veiculos.get(i));
                    }
                    int veiculoEscolhido = sc.nextInt();
                    sc.nextLine();

                    OrdemServico ordem = new OrdemServico(clientes.get(clienteEscolhido), veiculos.get(veiculoEscolhido));

                    System.out.println("Escolha os serviços (digite -1 para terminar):");
                    for (int i = 0; i < servicos.size(); i++) {
                        System.out.println(i + " - " + servicos.get(i));
                    }
                    int opcaoServico;
                    do {
                        opcaoServico = sc.nextInt();
                        if (opcaoServico >= 0 && opcaoServico < servicos.size()) {
                            ordem.adicionarServico(servicos.get(opcaoServico));
                        }
                    } while (opcaoServico != -1);

                    ordens.add(ordem);
                    System.out.println("Ordem de Serviço criada com sucesso!");
                    break;

                case 5:
                    if (ordens.isEmpty()) {
                        System.out.println("Nenhuma ordem cadastrada.");
                    } else {
                        for (OrdemServico o : ordens) {
                            System.out.println(o);
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 6:
                    System.out.print("Digite o nome ou CPF para busca: ");
                    String busca = sc.nextLine();
                    for (Cliente c : clientes) {
                        if (c.getNome().contains(busca) || c.getCpf().equals(busca)) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        sc.close();
    }
}

