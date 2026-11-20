package nur.prog3.basedatos.dao;

import nur.prog3.listas.ListaDoble;

public interface Dao<E> {
    ListaDoble<E> listar();
    E buscarPorId(int id);
    E guardar(E o);
    void eliminar(int id);
}
