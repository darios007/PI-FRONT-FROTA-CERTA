package controller;

import model.Veiculo;
import DataAccessObject.ArquivoDAO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class VeiculoController {

    private List<Veiculo> veiculos;
    private static final String NOME_ARQUIVO_VEICULOS = "veiculos.txt";

    public VeiculoController() {

        // Carrega dados do arquivo (se existirem)
        @SuppressWarnings("unchecked")
        List<Veiculo> dadosCarregados = (List<Veiculo>) ArquivoDAO.lerDados(NOME_ARQUIVO_VEICULOS);

        // Usa os dados carregados ou inicia lista vazia
        if (dadosCarregados != null) {
            this.veiculos = dadosCarregados;
        } else {
            this.veiculos = new ArrayList<>();
        }
    }

    // ============================================================
    // MÉTODOS AUXILIARES INTERNOS
    // ============================================================

    // Salva a lista atual no arquivo
    private void salvarDados() {
        ArquivoDAO.salvarDados(this.veiculos, NOME_ARQUIVO_VEICULOS);
    }

    // Normaliza a placa para maiúsculas e sem espaços
    private String normalizarPlaca(String placa) {
        if (placa == null) return null;
        return placa.trim().toUpperCase();
    }

    // Valida padrão brasileiro de placa (Mercosul ou formato antigo)
    private boolean placaValida(String placa) {
        if (placa == null) return false;

        String p = placa.trim().toUpperCase();
        return p.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}");
    }

    // ============================================================
    // CRUD: CRIAR / LER / ATUALIZAR / EXCLUIR
    // ============================================================

    // Cadastra um novo veículo (retorna true se OK)
    public boolean cadastrarVeiculo(Veiculo novoVeiculo) {

        if (novoVeiculo == null) return false;

        // Normaliza e valida placa
        String placa = normalizarPlaca(novoVeiculo.getPlaca());
        novoVeiculo.setPlaca(placa);

        if (!placaValida(placa)) {
            System.out.println("ERRO: Placa inválida → " + placa);
            return false;
        }

        // Impede cadastros duplicados
        if (buscarPorPlaca(placa) != null) {
            System.out.println("ERRO: Placa já cadastrada → " + placa);
            return false;
        }

        this.veiculos.add(novoVeiculo);
        salvarDados();
        return true;
    }

    // Busca um veículo pela placa
    public Veiculo buscarPorPlaca(String placa) {

        if (placa == null) return null;

        String placaNormalizada = normalizarPlaca(placa);

        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placaNormalizada)) {
                return v;
            }
        }
        return null;
    }

    // Retorna todos os veículos cadastrados
    public List<Veiculo> listarTodosVeiculos() {
        return new ArrayList<>(this.veiculos);
    }

    // Atualiza um veículo com novos dados
    public boolean atualizarVeiculo(Veiculo atualizado) {

        if (atualizado == null) return false;

        Veiculo existente = buscarPorPlaca(atualizado.getPlaca());

        if (existente == null) {
            System.out.println("ERRO: Veículo não encontrado para atualizar.");
            return false;
        }

        // Atualiza atributos do veículo já armazenado
        existente.setMarca(atualizado.getMarca());
        existente.setModelo(atualizado.getModelo());
        existente.setAnoFabricacao(atualizado.getAnoFabricacao());
        existente.setQuilometragem(atualizado.getQuilometragem());

        salvarDados();
        return true;
    }

    // Remove veículo pela placa
    public boolean excluirVeiculo(String placa) {

        Veiculo v = buscarPorPlaca(placa);

        if (v != null) {
            this.veiculos.remove(v);
            salvarDados();
            return true;
        }
        return false;
    }

    // ============================================================
    // RELATÓRIOS / ORDENAÇÕES
    // ============================================================

    // Retorna lista ordenada pela placa
    public List<Veiculo> listarOrdenadoPorPlaca() {

        List<Veiculo> lista = new ArrayList<>(this.veiculos);

        Collections.sort(lista, Comparator.comparing(Veiculo::getPlaca));
        return lista;
    }
}
