package DataAccessObject;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.Veiculo;
import model.TipoDespesa;
import model.Movimentacao;

/**
 * ArquivoDAO: suporta leitura/escrita de objetos serializados (.ser)
 * e de arquivos texto simples (.txt) para integração com o sistema de
 * persistência baseado em arquivos texto (veiculos.txt, tipos_despesa.txt, movimentacoes.txt).
 */
public class ArquivoDAO {

    // ============================================================
    // MÉTODO ADICIONADO PARA COMPATIBILIDADE COM CONTROLLERS
    // ============================================================
    public static Object lerDados(String nomeArquivo) {
        return carregarDados(nomeArquivo);
    }


    // Salva um objeto serializado no arquivo informado (fallback para .ser)
    public static void salvarDados(Object dados, String nomeArquivo) {
        try {
            if (nomeArquivo.endsWith(".txt")) {
                // trata listas com objetos de domínio
                if (dados instanceof List) {
                    List<?> list = (List<?>) dados;
                    List<String> lines = new ArrayList<>();
                    for (Object o : list) {
                        if (o instanceof Veiculo) {
                            Veiculo v = (Veiculo) o;
                            // formato: placa,marca,modelo,ano,status,quilometragem
                            lines.add(String.join(",",
                                    escape(v.getPlaca()),
                                    escape(v.getMarca()),
                                    escape(v.getModelo()),
                                    String.valueOf(v.getAnoFabricacao()),
                                    String.valueOf(v.isStatus()),
                                    String.valueOf(v.getQuilometragem())
                            ));
                        } else if (o instanceof TipoDespesa) {
                            TipoDespesa t = (TipoDespesa) o;
                            // formato: id,descricao
                            lines.add(String.join(",",
                                    String.valueOf(t.getId()),
                                    escape(t.getDescricao())
                            ));
                        } else if (o instanceof Movimentacao) {
                            Movimentacao m = (Movimentacao) o;
                            // formato: id,placaVeiculo,idTipoDespesa,descricao,data(YYYY-MM-DD),valor
                            lines.add(String.join(",",
                                    String.valueOf(m.getIdMovimentacao()),
                                    escape(m.getPlacaVeiculo()),
                                    String.valueOf(m.getIdTipoDespesa()),
                                    escape(m.getDescricao()),
                                    m.getData() != null ? m.getData().toString() : "",
                                    String.valueOf(m.getValor())
                            ));
                        } else {
                            // fallback para toString()
                            lines.add(escape(o.toString()));
                        }
                    }
                    Files.write(Paths.get(nomeArquivo), lines);
                    System.out.println("Dados salvos (txt): " + nomeArquivo);
                    return;
                }
            }
            // fallback para serialização binária
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
                oos.writeObject(dados);
                System.out.println("Dados salvos (ser): " + nomeArquivo);
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar dados.");
            e.printStackTrace();
        }
    }

    // Carrega um objeto do arquivo informado (pode ser List<...>)
    public static Object carregarDados(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            return null;
        }

        try {
            if (nomeArquivo.endsWith(".txt")) {
                List<String> lines = Files.readAllLines(Paths.get(nomeArquivo));
                if (nomeArquivo.contains("veiculos")) {
                    List<Veiculo> out = new ArrayList<>();
                    for (String l : lines) {
                        if (l == null || l.trim().isEmpty()) continue;
                        String[] p = splitCsvLine(l,6);
                        try {
                            String placa = unescape(p[0]);
                            String marca = unescape(p[1]);
                            String modelo = unescape(p[2]);
                            int ano = Integer.parseInt(p[3]);
                            boolean status = Boolean.parseBoolean(p[4]);
                            double km = Double.parseDouble(p[5]);
                            Veiculo v = new Veiculo(placa, marca, modelo, ano, status, km);
                            out.add(v);
                        } catch (Exception ex) {
                            // ignora linha inválida
                        }
                    }
                    return out;
                } else if (nomeArquivo.contains("tipos_despesa")) {
                    List<TipoDespesa> out = new ArrayList<>();
                    for (String l : lines) {
                        if (l == null || l.trim().isEmpty()) continue;
                        String[] p = splitCsvLine(l,2);
                        try {
                            int id = Integer.parseInt(p[0]);
                            String desc = unescape(p[1]);
                            TipoDespesa t = new TipoDespesa(id, desc);
                            out.add(t);
                        } catch (Exception ex) {}
                    }
                    return out;
                } else if (nomeArquivo.contains("movimentacoes")) {
                    List<Movimentacao> out = new ArrayList<>();
                    for (String l : lines) {
                        if (l == null || l.trim().isEmpty()) continue;
                        String[] p = splitCsvLine(l,6);
                        try {
                            int id = Integer.parseInt(p[0]);
                            String placa = unescape(p[1]);
                            int idTipo = Integer.parseInt(p[2]);
                            String desc = unescape(p[3]);
                            LocalDate data = p[4].isEmpty() ? null : LocalDate.parse(p[4]);
                            double valor = Double.parseDouble(p[5]);
                            Movimentacao m = new Movimentacao(id, placa, idTipo, desc, data, valor);
                            out.add(m);
                        } catch (Exception ex) {}
                    }
                    return out;
                } else {
                    // generic: return list of lines
                    return lines;
                }
            }

            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
                System.out.println("Dados carregados (ser): " + nomeArquivo);
                return ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Erro ao ler arquivo.");
                e.printStackTrace();
                return null;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    
    
    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace(",", "\\,");
    }

    private static String unescape(String s) {
        if (s == null) return "";
        return s.replace("\\,", ",").replace("\\\\", "\\");
    }



    private static String[] splitCsvLine(String line, int expected) {
        List<String> parts = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean esc = false;
        for (int i=0;i<line.length();i++) {
            char c = line.charAt(i);
            if (esc) {
                cur.append(c);
                esc = false;
            } else if (c == '\\') {
                esc = true;
            } else if (c == ',') {
                parts.add(cur.toString());
                cur.setLength(0);
            } else {
                cur.append(c);
            }
        }
        parts.add(cur.toString());
        // normalize length
        while (parts.size() < expected) parts.add("");
        return parts.toArray(new String[0]);
    }
}
