package controller;

import model.TipoDespesa;
import DataAccessObject.ArquivoDAO;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador responsável por gerenciar os tipos de despesa.
 * Faz o carregamento, persistência, cadastro, busca, atualização e exclusão.
 */
public class TipoDespesaController {

    private List<TipoDespesa> tiposDespesa;
    private static final String NOME_ARQUIVO_TIPOS = "tipos_despesa.txt";

    /**
     * Construtor que tenta carregar os tipos de despesa do arquivo.
     * Caso não exista arquivo, cria uma lista padrão inicial.
     */
    public TipoDespesaController() {

        @SuppressWarnings("unchecked")
        List<TipoDespesa> dadosCarregados =
                (List<TipoDespesa>) ArquivoDAO.lerDados(NOME_ARQUIVO_TIPOS);

        if (dadosCarregados != null) {
            this.tiposDespesa = dadosCarregados;
        } else {
            this.tiposDespesa = new ArrayList<>();

            // Tipos padrão iniciais
            tiposDespesa.add(new TipoDespesa(1, "Combustível"));
            tiposDespesa.add(new TipoDespesa(2, "Manutenção Mecânica"));
            tiposDespesa.add(new TipoDespesa(3, "IPVA / Taxas"));

            salvarDados();
        }
    }

    // Salva a lista atual no arquivo de persistência
    private void salvarDados() {
        ArquivoDAO.salvarDados(this.tiposDespesa, NOME_ARQUIVO_TIPOS);
    }

    // Gera o próximo ID válido com base no maior ID existente
    private int gerarProximoId() {
        if (tiposDespesa.isEmpty()) return 1;

        int max = 0;
        for (TipoDespesa t : tiposDespesa) {
            if (t.getId() > max) {
                max = t.getId();
            }
        }
        return max + 1;
    }

    /**
     * Cadastra um novo tipo de despesa.
     *
     * @param descricao Nome/descrição da despesa.
     * @return true se cadastrado com sucesso.
     */
    public boolean cadastrarTipoDespesa(String descricao) {

        if (descricao == null || descricao.trim().isEmpty()) {
            return false;
        }

        // Verifica duplicação de descrições
        for (TipoDespesa t : tiposDespesa) {
            if (t.getDescricao().equalsIgnoreCase(descricao.trim())) {
                return false;
            }
        }

        int id = gerarProximoId();
        TipoDespesa novo = new TipoDespesa(id, descricao.trim());

        tiposDespesa.add(novo);
        salvarDados();

        return true;
    }

    /**
     * Retorna uma lista com todos os tipos cadastrados.
     *
     * @return Lista de TipoDespesa.
     */
    public List<TipoDespesa> listarTodosTipos() {
        return new ArrayList<>(this.tiposDespesa);
    }

    /**
     * Busca um TipoDespesa pelo ID.
     *
     * @param id Identificador do tipo.
     * @return TipoDespesa encontrado ou null.
     */
    public TipoDespesa buscarPorId(int id) {
        for (TipoDespesa t : tiposDespesa) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    /**
     * Retorna o nome do tipo de despesa baseado no ID.
     *
     * @param id Identificador a ser buscado.
     * @return Nome da despesa ou aviso de não encontrado.
     */
    public String buscarNomePorId(int id) {
        TipoDespesa encontrado = buscarPorId(id);

        if (encontrado != null) {
            return encontrado.getDescricao();
        } else {
            return "ID " + id + " (Não Encontrado)";
        }
    }

    /**
     * Atualiza um registro existente de TipoDespesa.
     *
     * @param atualizado Objeto atualizado.
     * @return true se atualizado com sucesso.
     */
    public boolean atualizarTipoDespesa(TipoDespesa atualizado) {

        if (atualizado == null) return false;

        TipoDespesa antigo = buscarPorId(atualizado.getId());
        if (antigo == null) return false;

        antigo.setDescricao(atualizado.getDescricao());
        salvarDados();

        return true;
    }

    /**
     * Exclui um tipo de despesa pelo ID.
     *
     * @param id Identificador do tipo.
     * @return true se removido.
     */
    public boolean excluirTipoDespesa(int id) {
        TipoDespesa encontrado = buscarPorId(id);

        if (encontrado != null) {
            tiposDespesa.remove(encontrado);
            salvarDados();
            return true;
        }

        return false;
    }
}
