package model;

import java.io.Serializable;

public class Veiculo implements Serializable {

    private static final long serialVersionUID = 1L;

    // Dados principais do veículo
    private String placa;
    private String marca;
    private String modelo;
    private int anoFabricacao;
    private boolean status;            // Usado pela View para exibir situação do veículo
    private double quilometragem;      // Usado para registros adicionais de uso

    // Construtor padrão (mantido exatamente como enviado)
    public Veiculo() {
        this.placa = "";
        this.marca = "";
        this.modelo = "";
        this.anoFabricacao = 0;
        this.status = true;
        this.quilometragem = 0.0;
    }

    // Construtor usado quando é necessário informar quilometragem
    public Veiculo(String placa, String marca, String modelo,
                   int anoFabricacao, double quilometragem) {

        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.status = true;           // Considerado ativo por padrão
        this.quilometragem = quilometragem;
    }

    // Construtor compatível com leitura do ArquivoDAO (inclui status)
    public Veiculo(String placa, String marca, String modelo,
                   int anoFabricacao, boolean status, double quilometragem) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.status = status;
        this.quilometragem = quilometragem;
    }


    // ----------------------------
    // Getters
    // ----------------------------

    // Retorna a placa do veículo
    public String getPlaca() {
        return placa;
    }

    // Retorna a marca do veículo
    public String getMarca() {
        return marca;
    }

    // Retorna o modelo do veículo
    public String getModelo() {
        return modelo;
    }

    // Retorna o ano de fabricação (usado pela View na tabela)
    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    // Retorna o status do veículo (ativo/inativo)
    public boolean isStatus() {
        return status;
    }

    // Retorna a quilometragem registrada
    public double getQuilometragem() {
        return quilometragem;
    }

    // ----------------------------
    // Setters
    // ----------------------------

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setQuilometragem(double quilometragem) {
        this.quilometragem = quilometragem;
    }
}
