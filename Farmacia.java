import java.util.ArrayList;
import java.util.List;

public class Farmacia {
    public List<Medicamento> medicamentos;

    public Farmacia() {
        this.medicamentos = new ArrayList<>();
    }

    public void adicionarMedicamento(Medicamento medicamento) {
        this.medicamentos.add(medicamento);
    }

    public void listarMedicamentos() {
        for (Medicamento medicamento : medicamentos) {
            System.out.println(medicamento.nome);
        }
    }

    public Medicamento pesquisarMedicamento(String nome) {
        for (Medicamento medicamento : medicamentos) {
            if (medicamento.nome.equalsIgnoreCase(nome)) {
                return medicamento;
            }
        }
        return null;
    }

    public void venderMedicamento(String nomeMedicamento, int quantidade) {
        Medicamento medicamento = pesquisarMedicamento(nomeMedicamento);
        if (medicamento != null) {
            if (medicamento.quantidadeEstoque >= quantidade) {
                medicamento.quantidadeEstoque -= quantidade;
                double valorTotal = medicamento.preco * quantidade;
                System.out.println("Venda realizada com sucesso! Valor total: R$" + valorTotal);
            } else {
                System.out.println("Quantidade em estoque insuficiente.");
            }
        } else {
            System.out.println("Medicamento nao encontrado na farmacia.");
        }
    }

 
    }
