package nur.prog3.basedatos.conexion;

import javax.sql.DataSource;
import java.sql.SQLException;

public abstract class Conexion {

    protected DataSource dataSource;
    private static Conexion instancia;

    public static Conexion getInstancia() throws SQLException {
        if (instancia == null) {
            ConfiguracionBd cfg = ConfiguracionBd.getInstancia();
            if (cfg != null && cfg.getBaseDeDatos().equals("mysql"))
                instancia = new ConexionMysql();
            else
                instancia = null;
        }

        return instancia;
    }


    public DataSource getDataSource() {
        return dataSource;
    }
}
