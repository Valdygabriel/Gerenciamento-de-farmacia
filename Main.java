import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Farmacia farmacia = new Farmacia();

        Medicamento medicamento1 = new Medicamento("Dipirona", "Bayer", 10.0, 50);
        Medicamento medicamento2 = new Medicamento("Paracetamol", "Medley", 5.0, 100);

        farmacia.adicionarMedicamento(medicamento1);
        farmacia.adicionarMedicamento(medicamento2);

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            
            do {
                System.out.println("\nMenu:");
                System.out.println("1. Listar medicamentos");
                System.out.println("2. Pesquisar medicamento");
                System.out.println("3. Vender medicamento");
                System.out.println("4. Sair");
                System.out.print("Digite a opcao desejada: ");
                opcao = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcao) {
                    case 1 -> farmacia.listarMedicamentos();
                    case 2 -> {
                        System.out.print("Digite o nome do medicamento a pesquisar: ");
                        String nomeMedicamentoPesquisa = scanner.nextLine();
                        Medicamento medicamentoEncontrado = farmacia.pesquisarMedicamento(nomeMedicamentoPesquisa);
                        if (medicamentoEncontrado != null) {
                            System.out.println("Medicamento encontrado!");
                            System.out.println("Nome: " + medicamentoEncontrado.nome);
                            System.out.println("Fabricante: " + medicamentoEncontrado.fabricante);
                            System.out.println("Preco: " + medicamentoEncontrado.preco);
                            System.out.println("Quantidade em estoque: " + medicamentoEncontrado.quantidadeEstoque);
                        } else {
                            System.out.println("Medicamento nao encontrado na farmacia.");
                        }
                    }
                    case 3 -> {
                        // Opção 3 agora é vender
                        System.out.print("Digite o nome do medicamento a vender: ");
                        String nomeMedicamentoVenda = scanner.nextLine();
                        System.out.print("Digite a quantidade a vender: ");
                        int quantidade = scanner.nextInt();
                        scanner.nextLine();
                        farmacia.venderMedicamento(nomeMedicamentoVenda, quantidade);
                    }
                    case 4 -> System.out.println("Saindo do programa...");
                    default -> System.out.println("Opcao invalida!");
                }
            } while (opcao != 4);
        }
    }
}