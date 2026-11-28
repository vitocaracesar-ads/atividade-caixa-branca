
import java.sql.SQLException;

public class RepositorioUsuariosFake implements RepositorioUsuarios {

    @Override
    public String buscarNome(String usuario, String senha)
            throws SQLException {

        if ("erro".equals(usuario)) {
            throw new SQLException("Erro simulado durante a consulta.");
        }

        if ("vitoria".equals(usuario) && "123456".equals(senha)) {
            return "Vitoria";
        }

        return null;
    }
}
