package com.example.creditstats.service.impl;

import com.example.creditstats.entity.SolicitudPrestamoEntity;
import com.example.creditstats.repository.PrestamoRepository;
import com.example.creditstats.exception.entity.EntityAlreadyExistsException;
import com.example.creditstats.exception.entity.EntityNotFoundException;
import com.example.creditstats.service.iface.CrudCrediYa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PrestamosCrud implements CrudCrediYa<SolicitudPrestamoEntity, Integer> {

    private final PrestamoRepository prestamoRepository;

    @Override
    public void create(SolicitudPrestamoEntity entity) {
        if (existsById(entity.getIdSolicitud())) {
            throw new EntityAlreadyExistsException(
                    "Prestamo with id " + entity.getIdSolicitud() + " already exists"
            );
        }
        prestamoRepository.save(entity);
    }

    @Override
    public Optional<SolicitudPrestamoEntity> getById(Integer id) {
        SolicitudPrestamoEntity prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Prestamo with id " + id + " not found"));
        return Optional.of(prestamo);
    }

    @Override
    public List<SolicitudPrestamoEntity> getAll() {
        return prestamoRepository.findAll();
    }

    @Override
    public void update(SolicitudPrestamoEntity entity, Integer id) {
        if (existsById(id)) {
            prestamoRepository.save(entity);
        } else {
            throw new EntityNotFoundException("Prestamo with id " + id + " not found");
        }
    }

    @Override
    public void delete(Integer id) {
        if (existsById(id)) {
            prestamoRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Prestamo with id " + id + " not found");
        }
    }

    @Override
    public boolean existsById(Integer id) {
        return prestamoRepository.existsById(id);
    }
}
