package com.example.creditstats.repository;

import com.example.creditstats.entity.SolicitudPrestamoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestamoRepository extends JpaRepository<SolicitudPrestamoEntity, Integer> {
}
