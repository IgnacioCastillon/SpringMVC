package org.example.reto4spring2.controller;

import org.example.reto4spring2.entities.Hotel;
import org.example.reto4spring2.entities.Reserva;
import org.example.reto4spring2.services.HotelService;
import org.example.reto4spring2.services.ReservaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador MVC encargado de gestionar las operaciones
 * relacionadas con las reservas de hoteles.
 *
 * Permite crear, listar y eliminar reservas asociadas
 * a hoteles existentes, mostrando la información en
 * vistas HTML mediante Thymeleaf.
 */
@Controller
@RequestMapping("/reservas")
public class ReservaController {

    /**
     * Servicio encargado de la gestión de reservas.
     */
    private final ReservaService reservaService;

    /**
     * Servicio encargado de la gestión de hoteles.
     */
    private final HotelService hotelService;

    /**
     * Constructor que inyecta los servicios necesarios
     * para gestionar reservas y hoteles.
     *
     * @param reservaService servicio de reservas
     * @param hotelService servicio de hoteles
     */
    public ReservaController(ReservaService reservaService, HotelService hotelService) {
        this.reservaService = reservaService;
        this.hotelService = hotelService;
    }

    /**
     * Muestra el listado de todas las reservas almacenadas
     * en la base de datos.
     *
     * @param model modelo utilizado para enviar datos a la vista
     * @return vista con el listado de reservas
     */
    @GetMapping
    public String listarReservas(Model model) {
        model.addAttribute("reservas", reservaService.findAll());
        return "reservas";
    }

    /**
     * Muestra el formulario para crear una nueva reserva
     * asociada a un hotel concreto.
     *
     * @param id identificador del hotel
     * @param model modelo utilizado para enviar datos a la vista
     * @return vista del formulario de reservas o redirección
     * a hoteles si el hotel no existe
     */
    @GetMapping("/nueva/{id}")
    public String nuevaReserva(@PathVariable Long id, Model model) {

        Hotel hotel = hotelService.findHotelById(id);

        if (hotel == null) {
            return "redirect:/hoteles";
        }

        Reserva reserva = new Reserva();
        reserva.setHotel(hotel);

        model.addAttribute("reserva", reserva);
        model.addAttribute("hotel", hotel);

        return "reserva-form";
    }

    /**
     * Guarda una reserva asociada a un hotel existente.
     *
     * Antes de guardar la reserva, comprueba que se haya
     * seleccionado un hotel y que dicho hotel exista realmente
     * en la base de datos.
     *
     * @param reserva objeto reserva recibido desde el formulario
     * @param model modelo utilizado para enviar información a la vista
     * @return redirección al listado de reservas si todo va bien
     * o vuelta al formulario si hay error
     */
    @PostMapping("/guardar")
    public String save(@ModelAttribute Reserva reserva, Model model) {

        if (reserva.getHotel() == null || reserva.getHotel().getId() == null) {
            model.addAttribute("error", "Debe seleccionar un hotel");
            model.addAttribute("reserva", reserva);
            return "reserva-form";
        }

        Hotel hotel = hotelService.findHotelById(reserva.getHotel().getId());

        if (hotel == null) {
            model.addAttribute("error", "El hotel no existe");
            model.addAttribute("reserva", reserva);
            return "reserva-form";
        }

        reserva.setHotel(hotel);
        reservaService.save(reserva);

        return "redirect:/reservas?ok";
    }

    /**
     * Elimina una reserva de la base de datos a partir de su identificador.
     *
     * Este método recibe el id de la reserva desde un formulario,
     * borra la reserva correspondiente y redirige al listado
     * de reservas mostrando un mensaje de éxito.
     *
     * @param id identificador de la reserva a eliminar
     * @return redirección al listado de reservas
     */
    @PostMapping("/borrar")
    public String borrar(@RequestParam Long id) {
        reservaService.deleteById(id);
        return "redirect:/reservas?ok";
    }
}