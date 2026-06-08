/*
Use a versão Eager quando:
- A instância é sempre necessária
(por exemplo, configuração, logger, conexão global).
- Você quer simplificar e thred safety automática,
sem se preocupar com sincronização.
*/

public class DatabaseConnection {
    
    /*
    Esse código é executado no momento da carga da classe
    (class loading). E em Java, o processo de carregamento
    e inicialização de classes tem garantias de segurança
    de thread pelo próprio Java Language Specification.
    Ou seja:
    - A JVM garante que o DatabaseConnection.instance
    será criado apenas uma vez, mesmo que várias threads
    
    */
    // Instância é criada no momento da carga da classe
    private static final DatabaseConnection instance = new DatabaseConnection();
    
    // Construtor privado para impedir criação externa
    private DatabaseConnection() {
        System.out.println("Conectado ao banco de dados!");
    }
    
    // Construtor privado para impedir criação externa
    public static DatabaseConnection getInstance() {
        return instance;
    }
    
    // Para simular uma consulta SQL, sendo feito em um BD
    public void executarConsulta(String sql) {
        System.out.println("Executando consulta: " + sql);
    }
}