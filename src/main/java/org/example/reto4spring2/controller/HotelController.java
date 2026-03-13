package org.example.reto4spring2.controller;

import jakarta.servlet.http.HttpSession;
import org.example.reto4spring2.entities.Hotel;
import org.example.reto4spring2.services.HotelService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador MVC encargado de gestionar las vistas web
 * relacionadas con la entidad Hotel.
 *
 * Este controlador permite:
 * - Mostrar el listado completo de hoteles
 * - Mostrar el detalle de un hotel
 * - Filtrar hoteles por nombre, ciudad, estrellas o precio
 * - Guardar nuevos hoteles desde formularios web
 * - Actualizar hoteles desde formularios web
 */
@Controller
@RequestMapping("/hoteles")
public class HotelController {

    private final HotelService hotelService;

    /**
     * Constructor que inyecta el servicio de hoteles.
     *
     * @param hotelService servicio que contiene la lógica de negocio
     */
    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    /**
     * Muestra la lista completa de hoteles.
     *
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hoteles o redirección al login
     */
    @GetMapping
    public String findAll(Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        List<Hotel> hoteles = hotelService.findAll();
        model.addAttribute("hoteles", hoteles);
        return "hoteles";
    }

    /**
     * Muestra el detalle de un hotel por su id.
     *
     * @param id identificador del hotel
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hotel-detalle o redirección
     */
    @GetMapping("/{id}")
    public String findById(@PathVariable Long id, Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        Hotel hotel = hotelService.findHotelById(id);
        if (hotel == null) {
            return "redirect:/hoteles";
        }

        model.addAttribute("hotel", hotel);
        return "hotel-detalle";
    }

    /**
     * Filtra hoteles por nombre exacto.
     *
     * @param name nombre del hotel
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hoteles
     */
    @GetMapping("/nombre/{name}")
    public String findByNombre(@PathVariable String name, Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        Hotel hotel = hotelService.findHotelByNombre(name);

        if (hotel == null) {
            model.addAttribute("hoteles", List.of());
        } else {
            model.addAttribute("hoteles", List.of(hotel));
        }

        return "hoteles";
    }

    /**
     * Filtra hoteles por nombre parcial.
     *
     * @param name texto contenido en el nombre
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hoteles
     */
    @GetMapping("/nombre-like/{name}")
    public String findHotelByNombreLike(@PathVariable String name, Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        List<Hotel> lista = hotelService.findHotelByNombreLike(name);
        model.addAttribute("hoteles", lista);
        return "hoteles";
    }

    /**
     * Filtra hoteles por ciudad.
     *
     * @param ciudad ciudad a buscar
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hoteles
     */
    @GetMapping("/ciudad/{ciudad}")
    public String findHotelByCiudad(@PathVariable String ciudad, Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        List<Hotel> lista = hotelService.findHotelByCiudadLike(ciudad);
        model.addAttribute("hoteles", lista);
        return "hoteles";
    }

    /**
     * Filtra hoteles por rango de estrellas.
     *
     * @param min estrellas mínimas
     * @param max estrellas máximas
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hoteles
     */
    @GetMapping("/estrellas/{min}/{max}")
    public String findByEstrellasBetween(@PathVariable Integer min,
                                         @PathVariable Integer max,
                                         Model model,
                                         HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        List<Hotel> lista = hotelService.findHotelByEstrellasBetween(min, max);
        model.addAttribute("hoteles", lista);
        return "hoteles";
    }

    /**
     * Filtra hoteles por rango de precio por noche.
     *
     * @param min precio mínimo
     * @param max precio máximo
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hoteles
     */
    @GetMapping("/precio/{min}/{max}")
    public String findByPrecioBetween(@PathVariable Integer min,
                                      @PathVariable Integer max,
                                      Model model,
                                      HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        List<Hotel> lista = hotelService.findByPrecioNocheBetween(min, max);
        model.addAttribute("hoteles", lista);
        return "hoteles";
    }

    /**
     * Muestra el formulario para crear un hotel.
     *
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hotel-form
     */
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        model.addAttribute("hotel", new Hotel());
        return "hotel-form";
    }

    /**
     * Guarda un nuevo hotel recibido desde un formulario web.
     *
     * @param hotel objeto hotel enviado desde el formulario
     * @param session sesión del usuario
     * @return redirección al listado
     */
    @PostMapping("/guardar")
    public String save(@ModelAttribute Hotel hotel, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        hotelService.save(hotel);
        return "redirect:/hoteles";
    }

    /**
     * Muestra el formulario para editar un hotel.
     *
     * @param id identificador del hotel
     * @param model modelo para enviar datos a la vista
     * @param session sesión del usuario
     * @return plantilla hotel-edit-form.html o redirección
     */
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        Hotel hotel = hotelService.findHotelById(id);
        if (hotel == null) {
            return "redirect:/hoteles";
        }

        model.addAttribute("hotel", hotel);
        return "hotel-edit-form.html";
    }

    /**
     * Actualiza un hotel existente desde un formulario web.
     *
     * @param id identificador del hotel
     * @param hotel datos actualizados del hotel
     * @param session sesión del usuario
     * @return redirección al listado
     */
    @PostMapping("/actualizar/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Hotel hotel, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        Hotel existente = hotelService.findHotelById(id);
        if (existente == null) {
            return "redirect:/hoteles";
        }

        existente.setNombre(hotel.getNombre());
        existente.setCiudad(hotel.getCiudad());
        existente.setEstrellas(hotel.getEstrellas());
        existente.setPrecioNoche(hotel.getPrecioNoche());

        hotelService.save(existente);
        return "redirect:/hoteles";
    }


    @GetMapping("/buscar")
    public String buscarPorCiudad(@RequestParam(required = false) String ciudad,
                                  Model model,
                                  HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        if (ciudad == null || ciudad.isBlank()) {
            model.addAttribute("hoteles", hotelService.findAll());
        } else {
            model.addAttribute("hoteles", hotelService.findHotelByCiudadLike(ciudad));
        }

        return "hoteles";
    }

    @PostMapping("/borrar")
    public String borrar(@RequestParam Long id, HttpSession session) {

        hotelService.deleteById(id);

        return "redirect:/hoteles?ok";
    }


}