
package com.tienda.controller;

import com.tienda.service.ProductoService;
import com.tienda.service.CategoriaService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public ConsultaController(
            ProductoService productoService,
            CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    // Listado general
    @GetMapping("/listado")
    public String listado(Model model) {
        var productos = productoService.getProductos(false);

        model.addAttribute("productos", productos);
        cargarCategorias(model);

        return "/consultas/listado";
    }

    // Consulta derivada
    @PostMapping("/consultaDerivada")
    public String consultaDerivada(
            @RequestParam double precioInf,
            @RequestParam double precioSup,
            Model model) {

        var lista = productoService.consultaDerivada(
                precioInf, precioSup);

        model.addAttribute("productos", lista);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);

        cargarCategorias(model);

        return "/consultas/listado";
    }

    // Consulta JPQL
    @PostMapping("/consultaJPQL")
    public String consultaJPQL(
            @RequestParam double precioInf,
            @RequestParam double precioSup,
            Model model) {

        var productos = productoService.consultaJPQL(
                precioInf, precioSup);

        model.addAttribute("productos", productos);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);

        cargarCategorias(model);

        return "/consultas/listado";
    }

    // Consulta SQL nativa
    @PostMapping("/consultaSQL")
    public String consultaSQL(
            @RequestParam double precioInf,
            @RequestParam double precioSup,
            Model model) {

        var lista = productoService.consultaSQL(
                precioInf, precioSup);

        model.addAttribute("productos", lista);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);

        cargarCategorias(model);

        return "/consultas/listado";
    }

    // PRACTICA #2: Consulta ampliada
    @PostMapping("/consultaAmpliada")
    public String consultaAmpliada(
            @RequestParam Integer idCategoria,
            @RequestParam BigDecimal precioInf,
            @RequestParam BigDecimal precioSup,
            Model model) {

        cargarCategorias(model);

        model.addAttribute("idCategoriaActual", idCategoria);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);

        if (precioInf.compareTo(precioSup) > 0) {
            model.addAttribute("productos", List.of());
            model.addAttribute("mensajeConsulta",
                    "El precio mínimo no puede ser mayor que el precio máximo.");
        } else {
            var productos = productoService.consultaAmpliada(
                    idCategoria, precioInf, precioSup);

            model.addAttribute("productos", productos);
            model.addAttribute("mensajeConsulta",
                    "Resultados de la consulta ampliada: "
                    + productos.size() + " producto(s) encontrado(s).");
        }

        return "/consultas/listado";
    }

    // Cargar categorías activas
    private void cargarCategorias(Model model) {
        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
    }
}
