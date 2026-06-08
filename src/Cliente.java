public class Cliente {
    public static void main(String[] args) {
        // Obtendo a instância do Singleton
        DatabaseConnection conexao = DatabaseConnection.getInstance();
        
        // Usnado a instância para executar consultas
        conexao.executarConsulta("SELECT * FROM usuarios");
        
        // Chamado novamente (não cria nova instância)
        DatabaseConnection outraConexao = DatabaseConnection.getInstance();
        outraConexao.executarConsulta("UPDATE usuarios SET ativo = 1");
        
        // Verificando se são a mesma instância
        System.out.println("Mesma instancia? " + (conexao == outraConexao)); // 
        
    }
}