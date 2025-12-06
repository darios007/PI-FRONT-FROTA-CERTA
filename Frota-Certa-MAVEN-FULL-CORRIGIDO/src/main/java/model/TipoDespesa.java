package model;

import java.io.Serializable;

public class TipoDespesa implements Serializable {

    private static final long serialVersionUID = 1L;

    // Identificador único do tipo de despesa
    private int idTipoDespesa;

    // Texto descritivo do tipo de despesa
    private String descricao;

    // Construtor principal
    public TipoDespesa(int idTipoDespesa, String descricao) {
        this.idTipoDespesa = idTipoDespesa;
        this.descricao = descricao;
    }

    // Getters
    public int getIdTipoDespesa() {
        return idTipoDespesa;
    }

    public String getDescricao() {
        return descricao;
    }

    // Setter utilizado para edição do tipo de despesa
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Getter alternativo usado por partes específicas do sistema
    public int getId() {
        return idTipoDespesa;
    }
}
