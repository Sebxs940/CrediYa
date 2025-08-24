package com.example.creditstats.service.iface;

import java.util.List;
import java.util.Optional;

public interface CrudCrediYa <E, ID> {
    
        void create(E entity);
        Optional<E> getById(ID id);
        List<E> getAll();
        void update(E entity, ID id);
        void delete(ID id);
        boolean existsById(ID id);
        
}
