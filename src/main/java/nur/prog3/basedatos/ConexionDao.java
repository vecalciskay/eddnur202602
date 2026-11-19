package nur.prog3.basedatos;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;

public class ConexionDao {
    private MysqlDataSource dataSource;
    private static ConexionDao instance = new ConexionDao();
    public static ConexionDao getInstance() {
        if (instance == null) {
            instance = new ConexionDao();
        }
        return instance;
    }

    private ConexionDao() {
        // Esto solamente se hace una vez en la aplicación
        String url = "jdbc:mysql://localhost:3306/edd";
        String usuario = "root";
        String clave = "amigos123";
        dataSource = new MysqlDataSource();
        dataSource.setURL(url);
        dataSource.setUser(usuario);
        dataSource.setPassword(clave);
        // -----------------------------------------------
    }

    public DataSource getDataSource() {
        return dataSource;
    }
}
