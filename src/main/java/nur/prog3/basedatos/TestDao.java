package nur.prog3.basedatos;

import com.mysql.cj.jdbc.MysqlDataSource;

public class TestDao {
    public static void main(String[] args) {

        PersonaDAO dao = new PersonaDaoJdbc();
        dao.listarTodas().forEach(System.out::println);

        //dao.eliminar(1);
        //System.out.println("Eliminado el 1");

        //Persona p = new Persona(0, 192.3f, "Alberto");
        //p = dao.guardar(p);

        //Persona p = dao.buscarPorId(2);
        //System.out.println(p);
    }
}
