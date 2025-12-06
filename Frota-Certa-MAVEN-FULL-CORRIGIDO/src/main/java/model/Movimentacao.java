package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Movimentacao implements Serializable {

    private static final long serialVersionUID = 1L;

    // Identificador incremental da movimentação
    private int idMovimentacao;

    // Referência ao veículo (relacionado pela placa)
    private String placaVeiculo;

    // Referência ao tipo de despesa
    private int idTipoDespesa;

    // Valor monetário da movimentação
    private double valor;

    // Data em que o movimento ocorreu
    private LocalDate data;

    // Descrição detalhada da movimentação
    private String descricaoDetalhada;

    // Controle interno para gerar IDs automaticamente
    private static int proximoId = 1;

    // Construtor principal: cria movimentação com ID automático
    public Movimentacao(String placaVeiculo, int idTipoDespesa, double valor,
                        LocalDate data, String descricaoDetalhada) {

        this.idMovimentacao = proximoId++;
        this.placaVeiculo = placaVeiculo;
        this.idTipoDespesa = idTipoDespesa;
        this.valor = valor;
        this.data = data;
        this.descricaoDetalhada = descricaoDetalhada;
    }

    // Construtor com id (usado ao desserializar/ler de arquivo com id explícito)
    public Movimentacao(int id, String placaVeiculo, int idTipoDespesa, String descricaoDetalhada, LocalDate data, double valor) {
        this.idMovimentacao = id;
        this.placaVeiculo = placaVeiculo;
        this.idTipoDespesa = idTipoDespesa;
        this.descricaoDetalhada = descricaoDetalhada;
        this.data = data;
        this.valor = valor;
        // ajusta proximoId se necessário
        if (id >= proximoId) proximoId = id + 1;
    }


    // Getters
    public int getIdMovimentacao() {
        return idMovimentacao;
    }

    public String getPlacaVeiculo() {
        return placaVeiculo;
    }

    public int getIdTipoDespesa() {
        return idTipoDespesa;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    // Getter alternativo para compatibilidade com outras partes do sistema
    public String getDescricao() {
        return descricaoDetalhada;
    }

    public String getDescricaoDetalhada() {
        return descricaoDetalhada;
    }

    // Setters
    public void setPlacaVeiculo(String placaVeiculo) {
        this.placaVeiculo = placaVeiculo;
    }

    public void setIdTipoDespesa(int idTipoDespesa) {
        this.idTipoDespesa = idTipoDespesa;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setDescricaoDetalhada(String descricaoDetalhada) {
        this.descricaoDetalhada = descricaoDetalhada;
    }
}
