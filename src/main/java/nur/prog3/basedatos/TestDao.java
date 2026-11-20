package nur.prog3.basedatos;

import nur.prog3.basedatos.dao.ConstructorDao;
import nur.prog3.basedatos.dao.ConstructorDaoMysql;
import nur.prog3.basedatos.dao.PersonaDao;

public class TestDao {
    public static void main(String[] args) {

        /*
        PersonaDao dao = new PersonaDaoMysql();
        dao.listar().forEach(System.out::println);
        */

        ConstructorDao factory = ConstructorDao.getInstancia();
        PersonaDao personaDao = factory.getPersonaDao();
        personaDao.listar().forEach(System.out::println);


        //dao.eliminar(1);
        //System.out.println("Eliminado el 1");

        //Persona p = new Persona(0, 192.3f, "Alberto");
        //p = dao.guardar(p);

        //Persona p = dao.buscarPorId(2);
        //System.out.println(p);
    }
}
