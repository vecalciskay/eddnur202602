package nur.prog3.basedatos.dao;

import nur.prog3.basedatos.conexion.ConfiguracionBd;

public abstract class ConstructorDao {

    private static ConstructorDao instancia;
    public static ConstructorDao getInstancia() {
        if (instancia == null) {
            ConfiguracionBd cfg = ConfiguracionBd.getInstancia();
            if (cfg != null && cfg.getBaseDeDatos().equals("mysql"))
                instancia = new ConstructorDaoMysql();
            else
                instancia = null;
        }

        return instancia;
    }

    /**
     * Si hubieran mas tablas aqui se coloca el builder para cada una de ellas.
     * @return
     */
    public abstract PersonaDao getPersonaDao();
}
