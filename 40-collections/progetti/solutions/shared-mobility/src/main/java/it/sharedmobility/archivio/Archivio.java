package it.sharedmobility.archivio;

import java.util.List;

public interface Archivio<T> {

    int prossimoId();

    T salva(T elemento);

    T trova(int id);

    List<T> tutti();
}
