package com.neotec.rest.api.app.ms_solicitudes.repository;

import com.neotec.rest.api.app.ms_solicitudes.model.Solicitud;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class SolicitudRepository {

    private final Map<Long, Solicitud> solicitudes = new ConcurrentHashMap<>();
    private final AtomicLong idSolicitudGenerated = new AtomicLong(1);

    //Registrar solicitud
    public Solicitud save(Solicitud objsolicitud) {
        if (objsolicitud.getIdSolicitud() == null) {
            objsolicitud.setIdSolicitud(idSolicitudGenerated.getAndIncrement());
        }
        solicitudes.put(objsolicitud.getIdSolicitud(), objsolicitud);
        return objsolicitud;
    }

    //Buscar solicitud
    public Optional<Solicitud> findById(Long idSolicitud) {
        return Optional.ofNullable(solicitudes.get(idSolicitud));}

    //Listar Solicitudes
    public List<Solicitud> findAll() {
        return new ArrayList<>(solicitudes.values());
    }

    //Eliminar solicitud
    public void deleteById(Long idSolicitud) {
        solicitudes.remove(idSolicitud);
    }

    //Verificar si existe una solicitud
    public boolean existsById(Long idSolicitud) {
        return solicitudes.containsKey(idSolicitud);
    }

    //Cantidad de solicitudes
    public long count() {
        return solicitudes.size();
    }
};
