
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AutenticacaoRevisada {

    private String ultimoUsuario;
    private boolean autenticado;
    private RepositorioUsuarios repositorio;

    // Construtor para utilização com banco JDBC.
    public AutenticacaoRevisada() {
        this.repositorio = null;
    }

    // Construtor para utilização com repositório simulado.
    public AutenticacaoRevisada(RepositorioUsuarios repositorio) {
        this.repositorio = repositorio;
    }

    public Connection abrirConexao() throws SQLException {

        String url = System.getenv("DB_URL");
        String usuario = System.getenv("DB_USER");
        String senha = System.getenv("DB_PASSWORD");

        if (url == null || url.isBlank()
                || usuario == null || usuario.isBlank()
                || senha == null || senha.isBlank()) {
            throw new IllegalStateException(
                "As variáveis de ambiente do banco não foram configuradas."
            );
        }

        return DriverManager.getConnection(url, usuario, senha);
    }

    public boolean autenticar(String usuario, String senha)
            throws SQLException {

        autenticado = false;
        ultimoUsuario = null;

        if (usuario == null || usuario.isBlank()
                || senha == null || senha.isBlank()) {
            throw new IllegalArgumentException(
                "Usuário e senha devem ser informados."
            );
        }

        // Caminho utilizado nos testes com repositório simulado.
        if (repositorio != null) {
            ultimoUsuario = repositorio.buscarNome(usuario, senha);
            autenticado = ultimoUsuario != null;
            return autenticado;
        }

        // Caminho utilizado com banco JDBC.
        String sql =
            "SELECT nome FROM usuarios WHERE usuario = ? AND senha = ?";

        try (Connection conexao = abrirConexao();
             PreparedStatement comando =
                 conexao.prepareStatement(sql)) {

            comando.setString(1, usuario);
            comando.setString(2, senha);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    ultimoUsuario = resultado.getString("nome");
                    autenticado = true;
                }
            }
        }

        return autenticado;
    }

    public String getUltimoUsuario() {
        return ultimoUsuario;
    }

    public boolean isAutenticado() {
        return autenticado;
    }
}
