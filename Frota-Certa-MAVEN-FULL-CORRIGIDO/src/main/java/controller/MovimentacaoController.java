package controller;

import model.Movimentacao;
import DataAccessObject.ArquivoDAO;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador responsável por gerenciar movimentações da frota.
 * Lida com carregamento, persistência, registro e filtragem de dados.
 */
public class MovimentacaoController {

    private List<Movimentacao> movimentacoes;
    private static final String NOME_ARQUIVO_MOV = "movimentacoes.dat";

    /**
     * Construtor que tenta carregar os dados salvos no arquivo.
     * Caso não exista arquivo, inicia uma lista vazia.
     */
    public MovimentacaoController() {
        @SuppressWarnings("unchecked")
        List<Movimentacao> dadosCarregados =
                (List<Movimentacao>) ArquivoDAO.lerDados(NOME_ARQUIVO_MOV);

        if (dadosCarregados != null) {
            this.movimentacoes = dadosCarregados;
        } else {
            this.movimentacoes = new ArrayList<>();
        }
    }

    // Salva a lista atual de movimentações no arquivo
    private void salvarDados() {
        ArquivoDAO.salvarDados(this.movimentacoes, NOME_ARQUIVO_MOV);
    }

    /**
     * Registra uma nova movimentação e atualiza o arquivo persistido.
     *
     * @param mov Movimentação a ser adicionada.
     * @return true se o registro for bem-sucedido.
     */
    public boolean registrarMovimentacao(Movimentacao mov) {
        if (mov == null) {
            return false;
        }

        this.movimentacoes.add(mov);
        salvarDados();
        return true;
    }

    /**
     * Retorna todas as movimentações cadastradas.
     *
     * @return Lista completa de movimentações.
     */
    public List<Movimentacao> listarTodasMovimentacoes() {
        return this.movimentacoes;
    }

    /**
     * Busca todas as movimentações vinculadas a uma placa específica.
     *
     * @param placa Placa do veículo.
     * @return Lista filtrada de movimentações.
     */
    public List<Movimentacao> buscarGastosPorPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            return new ArrayList<>();
        }

        // Filtragem usando Stream API com comparação de placa ignorando maiúsculas/minúsculas
        return this.movimentacoes.stream()
                .filter(mov -> placa.equalsIgnoreCase(mov.getPlacaVeiculo()))
                .collect(Collectors.toList());
    }
}
