package com.example;

//biblioteca para SQLite3
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ModificarBanco {

    public static void criarTabelaCliente() {
        String sql = """
            CREATE TABLE IF NOT EXISTS usuarios (
                id INTEGER PRIMARY KEY,
                nome TEXT NOT NULL,
                idade INTEGER,
                email TEXT,
                telefone TEXT,
                curso TEXT,
                periodo INTEGER
            );
        """;

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:Banco.db");
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Tabela criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    public static void removerTabelaCliente() {
        String sql = """
            DELETE FROM usuarios;
            DELETE FROM sqlite_sequence WHERE name = 'usuarios';

        """;

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:Banco.db");
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Tabela removida com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao remover tabela: " + e.getMessage());
        }
    }

    public static void InserirDadosTabelaCliente() {

         String url = "jdbc:sqlite:Banco.db";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            //Verificar se a tabela já possui dados
            String countSQL = "SELECT COUNT(*) AS count FROM usuarios";
            var rs = stmt.executeQuery(countSQL);
            if (rs.next() && rs.getInt("count") > 0) {
                System.out.println("A tabela 'usuarios' já contém dados. Pulando a inserção massiva.");
                return; // Sai do método sem inserir nada
            }

            //Se estiver vazia
            String insertSql = """
            WITH RECURSIVE seq(id) AS (
        SELECT 1
        UNION ALL
        SELECT id + 1 FROM seq WHERE id < 5000
    ),
    nomes AS (
        SELECT value AS nome FROM json_each('[
            "Ana","Beatriz","Carla","Daniela","Elaine","Fernanda","Gabriela","Helena","Isabela","Jéssica",
            "Karina","Larissa","Mariana","Natália","Olívia","Patrícia","Rafaela","Sabrina","Talita","Vanessa",
            "Yara","Amanda","Bianca","Bruna","Clarice","Debora","Eduarda","Fabiana","Geovana","Heloisa",
            "Ingrid","Janaina","Katia","Letícia","Melissa","Nicole","Paula","Queila","Renata","Sara",
            "Bruno","Carlos","Daniel","Eduardo","Felipe","Gabriel","Hugo","Igor","João","Kleber",
            "Lucas","Marcos","Nathan","Otávio","Paulo","Rafael","Samuel","Tiago","Vinícius","Mateus",
            "Alex","Bernardo","Caio","Diego","Erick","Fábio","Gustavo","Henrique","Ivan","Jorge",
            "Kevin","Leandro","Maurício","Nicolas","Orlando","Pedro","Robson","Sérgio","Thiago","Vitor",
            "Adriana","Alana","Alice","Aline","Aurora","Brenda","Camila","Cecília","Cibele","Clara",
            "Daiane","Elisa","Esther","Flávia","Giovana","Iara","Joana","Lara","Lívia","Mirela",
            "Noemi","Priscila","Rúbia","Sônia","Tânia","Valéria","Viviane","Zoe"
        ]')
    ),
    cursos AS (
        SELECT value AS curso FROM json_each('[
            "Direito","Engenharia Civil","ADS","Psicologia","Moda","Biomedicina",
            "Nutrição","Arquitetura","Medicina","Administração","Física","Química",
            "Matemática","Odontologia","Veterinária","Engenharia Mecânica","Engenharia Elétrica",
            "Engenharia de Produção","Design Gráfico","Ciência da Computação","Marketing","Economia",
            "Jornalismo","Filosofia","História"
        ]')
    ),
    nomes_embaralhados AS (
        SELECT nome, ROW_NUMBER() OVER (ORDER BY RANDOM()) AS rn FROM nomes
    ),
    cursos_embaralhados AS (
        SELECT curso, ROW_NUMBER() OVER (ORDER BY RANDOM()) AS rn FROM cursos
    )
    INSERT INTO usuarios (id, nome, idade, email, telefone, curso, periodo)
    SELECT
        s.id,
        n.nome,
        ABS(RANDOM() % 18) + 18 AS idade,
        LOWER(REPLACE(REPLACE(REPLACE(n.nome, ' ', ''), 'é', 'e'), 'á', 'a')) || s.id || '@example.com' AS email,
        '(62)9' || printf('%08d', ABS(RANDOM() % 100000000)) AS telefone,
        c.curso,
        printf('%d período', ABS(RANDOM() % 8) + 1) AS periodo
    FROM seq s
    JOIN nomes_embaralhados n ON (s.id - 1) % (SELECT COUNT(*) FROM nomes) + 1 = n.rn
    JOIN cursos_embaralhados c ON (s.id - 1) % (SELECT COUNT(*) FROM cursos) + 1 = c.rn;
            """;

        stmt.execute(insertSql);
        System.out.println("Dados iniciais inseridos com sucesso (5000 registros)!");

    } catch (SQLException e) {
        System.out.println("Erro ao inserir os dados: " + e.getMessage());
    }
    }

    //para busca indexada
    public static void CriarIndex(){

        String sql = """
            CREATE INDEX IF NOT EXISTS Index_Nomes ON usuarios (nome);
        """;

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:Banco.db");
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Index criado com sucesso!!!!!!!!!!!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar index: " + e.getMessage());
        }
        

    }
}
