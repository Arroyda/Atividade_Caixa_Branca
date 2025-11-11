package login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Classe responsável pela conexão com o banco de dados e verificação de usuários.
 * Exemplo de melhoria de código com boas práticas e comentários.
*/
public class User {

    // Método responsável por conectar ao banco de dados
    public Connection conectarBD() {
        Connection conn = null;
        try {
            // Carrega o driver do MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // URL de conexão com parâmetros corretos
            String url = "jdbc:mysql://127.0.0.1:3306/test?user=lopes&password=123";

            // Cria a conexão com o banco
            conn = DriverManager.getConnection(url);

        } catch (Exception e) {
            System.out.println("Erro ao conectar ao banco: " + e.getMessage());
        }

        return conn;
    }

    /**
     * Método para verificar se o usuário e senha existem no banco de dados.
     * 
     * @param login Nome de login informado pelo usuário
     * @param senha Senha informada pelo usuário
     * @return true se o usuário existir e credenciais forem válidas, false caso contrário
    */
    public boolean verificarUsuario(String login, String senha) {
        boolean result = false;
        String nome = "";

        // Query com parâmetros para evitar SQL Injection
        String sql = "SELECT nome FROM usuarios WHERE login = ? AND senha = ?";

        // Tenta abrir conexão e executar a consulta
        try (Connection conn = conectarBD();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // Verifica se a conexão foi bem-sucedida
            if (conn == null) {
                System.out.println("Conexão nula. Não foi possível verificar o usuário.");
                return false;
            }

            // Define os parâmetros da consulta
            pst.setString(1, login);
            pst.setString(2, senha);

            // Executa a consulta
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    nome = rs.getString("nome");
                    result = true;
                    System.out.println("Usuário autenticado: " + nome);
                } else {
                    System.out.println("Usuário ou senha incorretos.");
                }
            }

        } catch (Exception e) {
            System.out.println("Erro ao verificar usuário: " + e.getMessage());
        }

        return result;
    }
}
