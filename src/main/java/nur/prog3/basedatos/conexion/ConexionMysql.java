package nur.prog3.basedatos.conexion;

import com.mysql.cj.jdbc.MysqlDataSource;

public class ConexionMysql extends Conexion {

    protected ConexionMysql() {
        ConfiguracionBd cfg = ConfiguracionBd.getInstancia();
        String url = "jdbc:mysql://" +
                cfg.getMysqlServer() + ":" + cfg.getMysqlPort() +
                "/" + cfg.getMysqlDatabase();
        String usuario = cfg.getMysqlUser();
        String clave = cfg.getMysqlPassword();
        MysqlDataSource ds = new MysqlDataSource();
        ds.setURL(url);
        ds.setUser(usuario);
        ds.setPassword(clave);
        // -----------------------------------------------
        dataSource = ds;
    }

}
