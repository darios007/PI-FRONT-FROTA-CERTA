package app;

import javax.swing.SwingUtilities;

import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import view.MenuPrincipalView;

/**
 * Classe principal da aplicação.
 * Responsável por inicializar os controladores e abrir a interface gráfica.
 */
public class MainApp {

    public static void main(String[] args) {

        // Inicialização dos controladores responsáveis pela lógica de negócio
        VeiculoController veiculoController = new VeiculoController();
        TipoDespesaController tipoDespesaController = new TipoDespesaController();
        MovimentacaoController movimentacaoController = new MovimentacaoController();

        // Criação da interface gráfica dentro da Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {

            // Instancia o menu principal e injeta os controladores necessários
            MenuPrincipalView menu = new MenuPrincipalView(
                    veiculoController,
                    tipoDespesaController,
                    movimentacaoController
            );

            // Exibe a janela principal da aplicação
            menu.setVisible(true);
        });
    }
}
