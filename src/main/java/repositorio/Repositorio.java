package repositorio;

import javax.jdo.JDOHelper;
import javax.jdo.PersistenceManager;
import javax.jdo.PersistenceManagerFactory;

public class Repositorio<T> implements IRepositorio{
    private PersistenceManagerFactory pmf;

    public Repositorio(String persistenceUnit){
    pmf = JDOHelper.getPersistenceManagerFactory("persistenceUnit");
    }

    @Override
    public void guardar(Object objeto) {
        PersistenceManager pm = pmf.getPersistenceManager();
        pm.makePersistent(objeto);
        pm.close();
    }

    @Override
    public Object consultar() {
        throw new UnsupportedOperationException("Unimplemented method 'consultar'");
    }

}
