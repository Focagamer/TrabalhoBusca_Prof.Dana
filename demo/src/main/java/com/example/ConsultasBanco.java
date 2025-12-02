package com.example;

//biblioteca para SQLite3
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
//bibliteca para busca por Hash
import java.util.HashMap;
import java.util.Map;
//tornar a palavra legivel para o hashmap
import java.text.Normalizer;

public class ConsultasBanco {

    public static class ResultadoBusca {
    public ArrayList<String> linhas = new ArrayList<>();
    public int quantidade;
    public long tempoMs;
    }
    //Função busca seq.
    public static ResultadoBusca BuscaSequencial(String nomeProcurado, int idadeProcurado, String cursoProcurado, String periodoProcurado) {

    ResultadoBusca resultado = new ResultadoBusca();

    String sql = "SELECT * FROM usuarios WHERE nome LIKE ? AND idade = ? AND curso LIKE ? AND periodo LIKE ?";

    long inicio = System.currentTimeMillis(); //tempo inicial

    try (Connection conn = DriverManager.getConnection("jdbc:sqlite:Banco.db");
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, "%" + nomeProcurado + "%");
        pstmt.setInt(2, idadeProcurado);
        pstmt.setString(3, "%" + cursoProcurado + "%");
        pstmt.setString(4, "%" + periodoProcurado + "%");

        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            String linha =
            "<html>" +
            "Nome: " + rs.getString("nome") + "<br>" +
            "Idade: " + rs.getInt("idade") + "<br>" +
            "Email: " + rs.getString("email") + "<br>" +
            "Telefone: " + rs.getString("telefone") + "<br>" +
            "Curso: " + rs.getString("curso") + "<br>" +
            "Período: " + rs.getString("periodo") +
            "<br><hr><br></html>";

            resultado.linhas.add(linha);
        }

    } catch (SQLException e) {
        resultado.linhas.add("Erro: " + e.getMessage());
    }

    resultado.quantidade = resultado.linhas.size(); //quant. de linhas

    resultado.tempoMs = System.currentTimeMillis() - inicio; //tempo final

    return resultado;
}
    //função busca ind.
    public static ResultadoBusca BuscaIndexada(String nomeProcurado, int idadeProcurado, String cursoProcurado, String periodoProcurado){

    long inicio = System.currentTimeMillis();
    ResultadoBusca resultado = new ResultadoBusca();

    String sql = "SELECT * FROM usuarios WHERE nome LIKE ? AND idade = ? AND curso LIKE ? AND periodo LIKE ?";

    try (Connection conn = DriverManager.getConnection("jdbc:sqlite:Banco.db");
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, "%" + nomeProcurado + "%");
        pstmt.setInt(2, idadeProcurado);
        pstmt.setString(3, "%" + cursoProcurado + "%");
        pstmt.setString(4, "%" + periodoProcurado + "%");


        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            String linha = "<html>" +
            "Nome: " + rs.getString("nome") + "<br>" +
            "Idade: " + rs.getInt("idade") + "<br>" +
            "Email: " + rs.getString("email") + "<br>" +
            "Telefone: " + rs.getString("telefone") + "<br>" +
            "Curso: " + rs.getString("curso") + "<br>" +
            "Período: " + rs.getString("periodo") +
            "<br><hr><br></html>";
            resultado.linhas.add(linha);
        }

        resultado.quantidade = resultado.linhas.size();
        resultado.tempoMs = System.currentTimeMillis() - inicio;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return resultado;
    }

    //daqui pra baixo é para busca por hash
    // Mapa hash que determina o nome -> números
    private static Map<String, String> tabelaHash = new HashMap<>();
    // transformasr dados do banco para o hash, USADA PARA CARREGAR PARA HASH

    public static void carregarTabelaHash() {
    tabelaHash.clear();
    String sql = "SELECT * FROM usuarios";

    try (Connection conn = DriverManager.getConnection("jdbc:sqlite:Banco.db");
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        int contador = 0;

        while (rs.next()) {

            // Normalizar textos
            String nome = normalizarTexto(rs.getString("nome"));
            String curso = normalizarTexto(rs.getString("curso"));
            String periodo = normalizarTexto(rs.getString("periodo"));
            int idade = rs.getInt("idade");

            // CHAVE COMPLETA
            String chave = nome + "-" + idade + "-" + curso + "-" + periodo;

            // Dados salvos no valor
            String dados = String.format("<html>" +
            "Nome: " + rs.getString("nome") + "<br>" +
            "Idade: " + rs.getInt("idade") + "<br>" +
            "Email: " + rs.getString("email") + "<br>" +
            "Telefone: " + rs.getString("telefone") + "<br>" +
            "Curso: " + rs.getString("curso") + "<br>" +
            "Período: " + rs.getString("periodo") +
            "<br><hr><br></html>"
            );

            tabelaHash.put(chave, dados);
            contador++;
        }

        System.out.println("✅ Hash carregado com " + contador + " registros.");

    } catch (SQLException e) {
        e.printStackTrace();
    }

    }
    
    // Função de busca por hash, ESSA SIM FAZ A BUSCA
    public static ResultadoBusca BuscaHash(String nomeProcurado, int idadeProcurado, String cursoProcurado, String periodoProcurado) {
    
    long inicio = System.currentTimeMillis();
    ResultadoBusca resultado = new ResultadoBusca();

    // Normalizar todos os campos
    String nomeN = normalizarTexto(nomeProcurado);
    String cursoN = normalizarTexto(cursoProcurado);
    String periodoN = normalizarTexto(periodoProcurado);

    // Criar chave exata
    String chave = nomeN + "-" + idadeProcurado + "-" + cursoN + "-" + periodoN;

    // Procurar no Hash
    if (tabelaHash.containsKey(chave)) {
        resultado.linhas.add(tabelaHash.get(chave));
    }

    resultado.quantidade = resultado.linhas.size();
    resultado.tempoMs = System.currentTimeMillis() - inicio;

    return resultado;
    }


public static String normalizarTexto(String texto) {
    if (texto == null) return "";
    String normalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);
    normalizado = normalizado.replaceAll("[\\p{InCombiningDiacriticalMarks}]", ""); // remove acentos
    return normalizado.trim().toLowerCase(); // tira espaços e deixa minúsculo
}


}