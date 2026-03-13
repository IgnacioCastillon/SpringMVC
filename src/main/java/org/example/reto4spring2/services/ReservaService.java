package org.example.reto4spring2.services;

import org.example.reto4spring2.entities.Reserva;
import org.example.reto4spring2.repositories.ReservaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio encargado de gestionar la lógica de negocio
 * relacionada con las reservas.
 */
@Service
public class ReservaService {

    /**
     * Repositorio que permite acceder a las reservas
     * almacenadas en la base de datos.
     */
    private final ReservaRepository reservaRepository;

    /**
     * Constructor que inyecta el repositorio de reservas.
     *
     * @param reservaRepository repositorio de reservas
     */
    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    /**
     * Guarda una reserva en la base de datos.
     *
     * @param reserva objeto reserva a guardar
     * @return reserva guardada
     */
    public Reserva save(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    /**
     * Devuelve todas las reservas almacenadas en la base de datos.
     *
     * @return lista de reservas
     */
    public List<Reserva> findAll() {
        return reservaRepository.findAll();
    }

    /**
     * Elimina una reserva de la base de datos a partir de su identificador.
     *
     * @param id identificador de la reserva a eliminar
     */
    public void deleteById(Long id) {
        reservaRepository.deleteById(id);
    }
}