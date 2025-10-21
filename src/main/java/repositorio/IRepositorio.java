package repositorio;

public interface IRepositorio<T> {
    void guardar(T objeto);
    T consultar();



}
