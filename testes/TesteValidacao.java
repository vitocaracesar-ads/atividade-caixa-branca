

public class TesteValidacao {

    public static void main(String[] args) {

        System.out.println("=== TESTES DE VALIDAÇÃO ===");

        testar("Usuário nulo", null, "senha");
        testar("Usuário vazio", "", "senha");
        testar("Senha nula", "usuario", null);
        testar("Senha vazia", "usuario", "");

        testarEstadoAposEntradaInvalida();

        System.out.println("\n=== TESTES DE AUTENTICAÇÃO ===");

        testarAutenticacao(
            "Credenciais corretas",
            "vitoria",
            "123456",
            true
        );

        testarAutenticacao(
            "Usuário inexistente",
            "desconhecido",
            "123456",
            false
        );

        testarAutenticacao(
            "Senha incorreta",
            "vitoria",
            "senhaerrada",
            false
        );

        testarErroConsulta();
        testarLimpezaAposFalha();
    }

    public static void testar(String nome, String usuario, String senha) {
        try {
            new AutenticacaoRevisada().autenticar(usuario, senha);
            System.out.println("FALHOU: " + nome);

        } catch (IllegalArgumentException e) {
            System.out.println("PASSOU: " + nome);

        } catch (Exception e) {
            System.out.println("FALHOU: " + nome);
        }
    }

    public static void testarEstadoAposEntradaInvalida() {
        AutenticacaoRevisada sistema = new AutenticacaoRevisada();

        try {
            sistema.autenticar("", "senha");
        } catch (IllegalArgumentException e) {
            boolean estadoCorreto =
                    !sistema.isAutenticado()
                    && sistema.getUltimoUsuario() == null;

            System.out.println(
                estadoCorreto
                    ? "PASSOU: Estado após entrada inválida"
                    : "FALHOU: Estado após entrada inválida"
            );
        } catch (Exception e) {
            System.out.println("FALHOU: Estado após entrada inválida");
        }
    }

    public static void testarAutenticacao(
            String nome,
            String usuario,
            String senha,
            boolean esperado) {

        try {
            AutenticacaoRevisada sistema =
                    new AutenticacaoRevisada(
                            new RepositorioUsuariosFake()
                    );

            boolean resultado = sistema.autenticar(usuario, senha);

            if (resultado == esperado) {
                System.out.println("PASSOU: " + nome);
            } else {
                System.out.println("FALHOU: " + nome);
            }

        } catch (Exception e) {
            System.out.println("FALHOU: " + nome
                    + " - " + e.getMessage());
        }
    }

    public static void testarErroConsulta() {
        try {
            AutenticacaoRevisada sistema =
                    new AutenticacaoRevisada(
                            new RepositorioUsuariosFake()
                    );

            sistema.autenticar("erro", "123456");

            System.out.println("FALHOU: Erro durante consulta");

        } catch (java.sql.SQLException e) {
            System.out.println("PASSOU: Erro durante consulta");

        } catch (Exception e) {
            System.out.println("FALHOU: Erro inesperado");
        }
    }


public static void testarLimpezaAposFalha() {

    AutenticacaoRevisada sistema =
            new AutenticacaoRevisada(
                    new RepositorioUsuariosFake()
            );

    try {
        // Primeira tentativa: autenticação bem-sucedida.
        sistema.autenticar("vitoria", "123456");

        // Segunda tentativa: senha incorreta.
        sistema.autenticar("vitoria", "senhaerrada");

        boolean estadoCorreto =
                !sistema.isAutenticado()
                && sistema.getUltimoUsuario() == null;

        if (estadoCorreto) {
            System.out.println(
                    "PASSOU: Limpeza do estado após falha"
            );
        } else {
            System.out.println(
                    "FALHOU: Limpeza do estado após falha"
            );
        }

    } catch (Exception e) {
        System.out.println(
                "FALHOU: Limpeza do estado - " + e.getMessage()
        );
    }
}

}
