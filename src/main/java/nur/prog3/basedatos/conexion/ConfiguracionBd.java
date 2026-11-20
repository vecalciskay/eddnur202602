package nur.prog3.basedatos.conexion;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfiguracionBd {
    private static final Logger logger = LogManager.getRootLogger();
    private static ConfiguracionBd instancia;
    private String baseDeDatos;
    private String mysqlServer;
    private String mysqlUser;
    private String mysqlPassword;
    private int mysqlPort;
    private String mysqlDatabase;
    private String posgresServer;
    private String posgresUser;
    private String posgresPassword;
    private String posgresDatabase;
    private int posgresPort;
    public static ConfiguracionBd getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionBd();
        }
        return instancia;
    }

    /**
     * Crea el archivo de configuracion leyendo las propiedades en el archivo
     * resources/config.properties
     */
    private ConfiguracionBd() {
        Properties prop = new Properties();

        valoresPorDefecto();

        try (InputStream input = nur.prog3.imagenes.objetos.Configuracion.class.getClassLoader().getResourceAsStream("config.properties")) {

            if (input == null) {
                logger.warn("No se pudo encontrar el archivo de configuracion, tomando valores por defecto");
                return;
            }

            prop.load(input);

            String entrada = prop.getProperty("baseDatos");
            if (entrada != null)
                this.baseDeDatos = entrada;

            entrada = prop.getProperty("mysql.server");
            if (entrada != null)
                this.mysqlServer = entrada;
            entrada = prop.getProperty("mysql.user");
            if (entrada != null)
                this.mysqlUser = entrada;
            entrada = prop.getProperty("mysql.password");
            if (entrada != null)
                this.mysqlPassword = entrada;
            entrada = prop.getProperty("mysql.port");
            if (entrada != null)
                this.mysqlPort = Integer.parseInt(entrada);
            entrada = prop.getProperty("mysql.database");
            if (entrada != null)
                this.mysqlDatabase = entrada;
            entrada = prop.getProperty("posgres.server");
            if (entrada != null)
                this.posgresServer = entrada;
            entrada = prop.getProperty("posgres.user");
            if (entrada != null)
                this.posgresUser = entrada;
            entrada = prop.getProperty("posgres.password");
            if (entrada != null)
                this.posgresPassword = entrada;
            entrada = prop.getProperty("posgres.database");
            if (entrada != null)
                this.posgresDatabase = entrada;
            entrada = prop.getProperty("posgres.port");
            if (entrada != null)
                this.posgresPort = Integer.parseInt(entrada);
        } catch (IOException ex) {
            logger.error("Error al leer el archivo de configuracion", ex);
        }
    }

    private void valoresPorDefecto() {
        baseDeDatos = "mysql";
    }

    public String getBaseDeDatos() {
        return baseDeDatos;
    }

    public String getMysqlServer() {
        return mysqlServer;
    }

    public String getMysqlUser() {
        return mysqlUser;
    }

    public String getMysqlPassword() {
        return mysqlPassword;
    }

    public int getMysqlPort() {
        return mysqlPort;
    }

    public String getMysqlDatabase() {
        return mysqlDatabase;
    }

    public String getPosgresServer() {
        return posgresServer;
    }

    public String getPosgresUser() {
        return posgresUser;
    }

    public String getPosgresPassword() {
        return posgresPassword;
    }

    public String getPosgresDatabase() {
        return posgresDatabase;
    }

    public int getPosgresPort() {
        return posgresPort;
    }
}
