import java.sql.SQLException;

public interface RepositorioUsuarios {

    String buscarNome(String usuario, String senha)
            throws SQLException;
}

