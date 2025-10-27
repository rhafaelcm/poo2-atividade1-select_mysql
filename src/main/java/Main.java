import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Classe principal para demonstração de conexão JDBC com MySQL
 * Atividade 4 - Programação Orientada a Objetos II
 */
public class Main {
    
    // Configurações de conexão com o banco de dados
    private static final String URL = "jdbc:mysql://localhost:3306/testdb?useUnicode=true&characterEncoding=UTF-8";
    private static final String USUARIO = "usuario";
    private static final String SENHA = "senha123";
    
    public static void main(String[] args) {
        Connection conexao = null;
        Statement statement = null;
        ResultSet resultSet = null;
        
        try {
            // Estabelecer conexão com o banco de dados
            System.out.println("Conectando ao banco de dados MySQL...");
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conexão estabelecida com sucesso!");
            
            // Criar statement para executar consultas
            statement = conexao.createStatement();
            
            // Executar consulta SELECT
            System.out.println("\nExecutando consulta SELECT...");
            String sql = "SELECT * FROM usuarios";
            resultSet = statement.executeQuery(sql);
            
            // Processar e exibir resultados
            System.out.println("\n=== RESULTADOS DA CONSULTA ===");
            System.out.println("ID\tNome\t\t\tEmail");
            System.out.println("----------------------------------------");
            
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String nome = resultSet.getString("nome");
                String email = resultSet.getString("email");
                
                System.out.printf("ID: %d, Nome: %s, Email: %s%n", id, nome, email);
            }
            
            System.out.println("\nConsulta executada com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ou executar consulta:");
            System.err.println("Código do erro: " + e.getErrorCode());
            System.err.println("Mensagem: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fechar recursos
            try {
                if (resultSet != null) {
                    resultSet.close();
                    System.out.println("ResultSet fechado.");
                }
                if (statement != null) {
                    statement.close();
                    System.out.println("Statement fechado.");
                }
                if (conexao != null) {
                    conexao.close();
                    System.out.println("Conexão fechada.");
                }
            } catch (SQLException e) {
                System.err.println("Erro ao fechar recursos:");
                e.printStackTrace();
            }
        }
    }
}
