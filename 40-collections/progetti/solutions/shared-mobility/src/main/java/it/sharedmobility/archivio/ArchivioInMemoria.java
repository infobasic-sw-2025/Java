package it.sharedmobility.archivio;

import it.sharedmobility.eccezione.RisorsaNonTrovataException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class ArchivioInMemoria<T> implements Archivio<T> {

    private final Map<Integer, T> elementi = new LinkedHashMap<>();
    private int ultimoId;

    protected abstract int idDi(T elemento);

    protected abstract String nomeRisorsa();

    @Override
    public int prossimoId() {
        ultimoId++;
        return ultimoId;
    }

    @Override
    public T salva(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Non si salva un elemento nullo");
        }
        elementi.put(idDi(elemento), elemento);
        return elemento;
    }

    @Override
    public T trova(int id) {
        T elemento = elementi.get(id);
        if (elemento == null) {
            throw new RisorsaNonTrovataException(nomeRisorsa(), id);
        }
        return elemento;
    }

    @Override
    public List<T> tutti() {
        return new ArrayList<>(elementi.values());
    }
}
