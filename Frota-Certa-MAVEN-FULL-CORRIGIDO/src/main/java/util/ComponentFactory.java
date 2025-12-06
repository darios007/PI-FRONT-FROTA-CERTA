package util;

import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Insets;

public class ComponentFactory {

    /**
     * Cria um botão estilizado como um 'Card' com fundo preto, borda roxa e texto roxo.
     */
    public static JButton criarCardBotao(String titulo, String subtitulo, Color corBorda, Color corFundo, Color corTextoTitulo, String actionCommand) {
        JButton button = new JButton();

        button.setLayout(new BorderLayout(5, 5));

        // Uso de HTML para quebrar linha e formatar texto
        String htmlText = String.format(
                "<html><center><b><font color='#%s' size='+1'>%s</font></b><br><font size='-1'>%s</font></center></html>",
                Integer.toHexString(corTextoTitulo.getRGB()).substring(2), // Converte Color para código Hex para o HTML
                titulo,
                subtitulo
        );
        button.setText(htmlText);

        button.setFont(EstiloUI.FONTE_PADRAO);

        // Define o fundo do botão como preto
        button.setBackground(corFundo);

        button.setFocusPainted(false);

        // Borda roxa
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(corBorda, 2), // Borda de 2px roxa
                BorderFactory.createEmptyBorder(25, 10, 25, 10) // Padding interno
        ));

        button.setActionCommand(actionCommand);
        return button;
    }
}