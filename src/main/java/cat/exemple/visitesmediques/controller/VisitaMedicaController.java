package cat.exemple.visitesmediques.controller;

import cat.exemple.visitesmediques.model.VisitaMedica;
import cat.exemple.visitesmediques.service.VisitaMedicaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/visites")
public class VisitaMedicaController {

    @Autowired
    private VisitaMedicaService visitaMedicaService;

    // Mostrar totes les visites (READ)
    @GetMapping
    public String llistarVisites(Model model) {
        model.addAttribute("visites", visitaMedicaService.findAll());
        return "visites/llista";
    }

    // Mostrar formulari per crear nova visita (CREATE - formulari)
    @GetMapping("/nova")
    public String mostrarFormulariNova(Model model) {
        model.addAttribute("visita", new VisitaMedica());
        model.addAttribute("titol", "Nova Visita Mèdica");
        return "visites/formulari";
    }

    // Guardar nova visita (CREATE - processament)
    @PostMapping("/guardar")
    public String guardarVisita(@Valid @ModelAttribute("visita") VisitaMedica visita,
                                BindingResult result,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("titol", visita.getIdVisita() == null ? "Nova Visita Mèdica" : "Editar Visita Mèdica");
            return "visites/formulari";
        }

        visitaMedicaService.save(visita);
        
        if (visita.getIdVisita() == null) {
            redirectAttributes.addFlashAttribute("missatge", "Visita creada correctament!");
        } else {
            redirectAttributes.addFlashAttribute("missatge", "Visita actualitzada correctament!");
        }
        
        return "redirect:/visites";
    }

    // Mostrar formulari per editar visita (UPDATE - formulari)
    @GetMapping("/editar/{id}")
    public String mostrarFormulariEditar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<VisitaMedica> visita = visitaMedicaService.findById(id);
        
        if (visita.isPresent()) {
            model.addAttribute("visita", visita.get());
            model.addAttribute("titol", "Editar Visita Mèdica");
            return "visites/formulari";
        } else {
            redirectAttributes.addFlashAttribute("error", "La visita no existeix!");
            return "redirect:/visites";
        }
    }

    // Veure detalls d'una visita (READ - detall)
    @GetMapping("/veure/{id}")
    public String veureVisita(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<VisitaMedica> visita = visitaMedicaService.findById(id);
        
        if (visita.isPresent()) {
            model.addAttribute("visita", visita.get());
            return "visites/detall";
        } else {
            redirectAttributes.addFlashAttribute("error", "La visita no existeix!");
            return "redirect:/visites";
        }
    }

    // Eliminar visita (DELETE)
    @GetMapping("/eliminar/{id}")
    public String eliminarVisita(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            visitaMedicaService.deleteById(id);
            redirectAttributes.addFlashAttribute("missatge", "Visita eliminada correctament!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar la visita!");
        }
        return "redirect:/visites";
    }

    // Redirecció de l'arrel a /visites
    @GetMapping("/")
    public String redirectToVisites() {
        return "redirect:/visites";
    }
}
