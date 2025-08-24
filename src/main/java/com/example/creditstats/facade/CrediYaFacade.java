package com.example.creditstats.facade;

import com.example.creditstats.entity.SolicitudPrestamoEntity;
import com.example.creditstats.service.iface.CrudCrediYa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CrediYaFacade {

    private final CrudCrediYa<SolicitudPrestamoEntity, Integer> prestamosCrud;

    public void create(SolicitudPrestamoEntity prestamo) {
        prestamosCrud.create(prestamo);
    }

    public List<SolicitudPrestamoEntity> getAll() {
        return prestamosCrud.getAll();
    }

    public Optional<SolicitudPrestamoEntity> getById(Integer id) {
        return prestamosCrud.getById(id);
    }

    public void update(SolicitudPrestamoEntity prestamo, Integer id) {
        prestamosCrud.update(prestamo, id);
    }

    public void delete(Integer id) {
        prestamosCrud.delete(id);
    }
}
