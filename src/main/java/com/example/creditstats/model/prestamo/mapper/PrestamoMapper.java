package com.example.creditstats.model.prestamo.mapper;

import com.example.creditstats.entity.SolicitudPrestamoEntity;
import com.example.creditstats.model.prestamo.dto.Prestamo;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PrestamoMapper {

    Prestamo toDto(SolicitudPrestamoEntity entity);

    SolicitudPrestamoEntity toEntity(Prestamo dto);

    List<Prestamo> toDtoList(List<SolicitudPrestamoEntity> entities);

    void updateEntityFromDto(Prestamo dto, @MappingTarget SolicitudPrestamoEntity entity);
}
