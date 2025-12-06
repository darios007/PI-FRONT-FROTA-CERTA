package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import model.Movimentacao;
import model.Veiculo;
import util.EstiloUI;

import java.awt.*;
import java.util.List;

public class RelatoriosView extends JFrame {

    private final MovimentacaoController movimentacaoController;
    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;

    private JTextField placaField;
    private JButton btnPesquisar;
    private JLabel descricaoVeiculoLabel, totalGastoLabel;
    private JTable tabelaGastos;
    private DefaultTableModel tableModel;

    public RelatoriosView(VeiculoController veiculoController,
                          TipoDespesaController tipoDespesaController,
                          MovimentacaoController movimentacaoController) {

        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;
        this.movimentacaoController = movimentacaoController;

        configurarJanela();
        montarLayout();
        adicionarListeners();
    }

    // -----------------------------
    // CONFIGURAÇÃO DA JANELA
    // -----------------------------
    private void configurarJanela() {
        setTitle("Relatórios Financeiros por Veículo");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(EstiloUI.COR_FUNDO_JANELA);
    }

    // -----------------------------
    // MONTAGEM DO LAYOUT
    // -----------------------------
    private void montarLayout() {
        add(criarPainelTopo(), BorderLayout.NORTH);
        add(criarPainelCentral(), BorderLayout.CENTER);
    }

    private JPanel criarPainelTopo() {
        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        painelTopo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelTopo.setBorder(new EmptyBorder(10, 0, 0, 0));

        placaField = criarCampoTexto(10);
        btnPesquisar = criarBotao("Gerar Relatório", EstiloUI.COR_PRINCIPAL);
        JButton btnVoltar = criarBotao("Voltar ao Menu Principal", Color.GRAY.darker());

        painelTopo.add(criarLabel("Placa do Veículo:"));
        painelTopo.add(placaField);
        painelTopo.add(btnPesquisar);
        painelTopo.add(btnVoltar);

        btnVoltar.addActionListener(e -> {
            dispose();
            new MenuPrincipalView(veiculoController, tipoDespesaController, movimentacaoController).setVisible(true);
        });

        return painelTopo;
    }

    private JPanel criarPainelCentral() {
        JPanel painelCentral = new JPanel(new GridLayout(1, 2, 15, 0));
        painelCentral.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelCentral.setBorder(new EmptyBorder(0, 15, 15, 15));

        painelCentral.add(criarPainelEsquerdo());
        painelCentral.add(criarPainelDireito());

        return painelCentral;
    }

    private JPanel criarPainelEsquerdo() {
        JPanel painelEsquerdo = new JPanel();
        painelEsquerdo.setLayout(new BoxLayout(painelEsquerdo, BoxLayout.Y_AXIS));
        painelEsquerdo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelEsquerdo.setBorder(criarBordaComTitulo("Descrição do Veículo e Totais"));

        descricaoVeiculoLabel = criarLabelDescricao("Status: Aguardando pesquisa...");
        totalGastoLabel = criarLabelTotal("Total Gasto: R$ 0,00");

        painelEsquerdo.add(Box.createRigidArea(new Dimension(0, 20)));
        painelEsquerdo.add(descricaoVeiculoLabel);
        painelEsquerdo.add(Box.createRigidArea(new Dimension(0, 30)));
        painelEsquerdo.add(totalGastoLabel);
        painelEsquerdo.add(Box.createVerticalGlue());

        return painelEsquerdo;
    }

    private JPanel criarPainelDireito() {
        String[] colunas = {"Data", "Tipo de Gasto", "Descrição", "Valor"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tabelaGastos = new JTable(tableModel);
        estilizarTabela(tabelaGastos);

        JScrollPane scrollPane = new JScrollPane(tabelaGastos);
        scrollPane.setBorder(criarBordaComTitulo("Gastos Detalhados"));
        scrollPane.getViewport().setBackground(EstiloUI.COR_FUNDO_JANELA.darker());

        JPanel painelDireito = new JPanel(new BorderLayout());
        painelDireito.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelDireito.add(scrollPane, BorderLayout.CENTER);

        return painelDireito;
    }

    // -----------------------------
    // MÉTODOS AUXILIARES DE ESTILO
    // -----------------------------
    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(EstiloUI.FONTE_PADRAO);
        label.setForeground(EstiloUI.COR_TEXTO_CLARO);
        return label;
    }

    private JLabel criarLabelDescricao(String texto) {
        JLabel label = criarLabel(texto);
        label.setFont(EstiloUI.FONTE_PADRAO.deriveFont(Font.PLAIN, 15f));
        return label;
    }

    private JLabel criarLabelTotal(String texto) {
        JLabel label = criarLabel(texto);
        label.setFont(EstiloUI.FONTE_TITULO_SECAO.deriveFont(Font.BOLD, 22f));
        label.setForeground(EstiloUI.COR_PRINCIPAL.brighter());
        return label;
    }

    private JTextField criarCampoTexto(int colunas) {
        JTextField campo = new JTextField(colunas);
        campo.setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO);
        campo.setForeground(EstiloUI.COR_TEXTO_CLARO);
        campo.setCaretColor(EstiloUI.COR_PRINCIPAL);
        campo.setBorder(BorderFactory.createLineBorder(EstiloUI.COR_BORDA.darker(), 1));
        return campo;
    }

    private JButton criarBotao(String texto, Color corFundo) {
        JButton button = new JButton(texto);
        button.setFont(EstiloUI.FONTE_BOTAO);
        button.setBackground(corFundo);
        button.setForeground(EstiloUI.COR_TEXTO_CLARO);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(180, 35));
        return button;
    }

    private TitledBorder criarBordaComTitulo(String titulo) {
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(EstiloUI.COR_BORDA, 1), titulo);
        border.setTitleFont(EstiloUI.FONTE_TITULO_SECAO.deriveFont(Font.BOLD, 16f));
        border.setTitleColor(EstiloUI.COR_TEXTO_CLARO.darker());
        return border;
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setBackground(EstiloUI.COR_FUNDO_JANELA.darker());
        tabela.setForeground(EstiloUI.COR_TEXTO_CLARO);
        tabela.setFont(EstiloUI.FONTE_PADRAO);
        tabela.setGridColor(EstiloUI.COR_BORDA.darker());
        tabela.setRowHeight(25);

        tabela.getTableHeader().setBackground(EstiloUI.COR_PRINCIPAL);
        tabela.getTableHeader().setForeground(EstiloUI.COR_TEXTO_CLARO);
        tabela.getTableHeader().setFont(EstiloUI.FONTE_BOTAO);
        tabela.getTableHeader().setPreferredSize(new Dimension(tabela.getTableHeader().getWidth(), 30));

        tabela.setSelectionBackground(EstiloUI.COR_PRINCIPAL.darker().darker());
        tabela.setSelectionForeground(EstiloUI.COR_TEXTO_CLARO);
    }

    // -----------------------------
    // LISTENERS E LÓGICA
    // -----------------------------
    private void adicionarListeners() {
        btnPesquisar.addActionListener(e -> gerarRelatorio());
    }

    private void gerarRelatorio() {
        String placa = placaField.getText().trim().toUpperCase();

        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe a placa para gerar o relatório.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Veiculo veiculo = veiculoController.buscarPorPlaca(placa);

        if (veiculo == null) {
            JOptionPane.showMessageDialog(this, "Veículo com placa " + placa + " não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            atualizarDescricao(null, 0.0);
            return;
        }

        List<Movimentacao> gastos = movimentacaoController.buscarGastosPorPlaca(placa);
        carregarTabela(gastos);

        double totalGasto = gastos != null ? gastos.stream().mapToDouble(Movimentacao::getValor).sum() : 0.0;
        atualizarDescricao(veiculo, totalGasto);
    }

    private void carregarTabela(List<Movimentacao> gastos) {
        tableModel.setRowCount(0);
        if (gastos == null || gastos.isEmpty()) return;

        for (Movimentacao mov : gastos) {
            String tipoGastoNome = tipoDespesaController.buscarNomePorId(mov.getIdTipoDespesa());
            tableModel.addRow(new Object[]{
                    mov.getData(),
                    tipoGastoNome,
                    mov.getDescricao(),
                    String.format("R$ %.2f", mov.getValor())
            });
        }
    }

    private void atualizarDescricao(Veiculo veiculo, double totalGasto) {
        if (veiculo != null) {
            String status = veiculo.isStatus() ? "ATIVO" : "INATIVO";
            descricaoVeiculoLabel.setText(String.format(
                    "<html><b>Placa:</b> %s<br><b>Marca:</b> %s<br><b>Modelo:</b> %s<br><b>Ano:</b> %d<br><b>Status:</b> %s</html>",
                    veiculo.getPlaca(),
                    veiculo.getMarca(),
                    veiculo.getModelo(),
                    veiculo.getAnoFabricacao(),
                    status
            ));
        } else {
            descricaoVeiculoLabel.setText(criarLabelDescricao("Status: Veículo não encontrado.").getText());
        }
        totalGastoLabel.setText(String.format("Total Gasto: R$ %.2f", totalGasto));
    }
}
