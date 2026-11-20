package nur.prog3.basedatos.dao;

public class ConstructorDaoMysql extends ConstructorDao {
    protected ConstructorDaoMysql() {}

    public PersonaDao getPersonaDao() {
        return new  PersonaDaoMysql();
    }
}
