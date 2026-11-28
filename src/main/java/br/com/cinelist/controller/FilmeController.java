package br.com.cinelist.controller;
 
import java.util.List;
import java.util.Optional;
 
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
 
import br.com.cinelist.model.Filme;
import br.com.cinelist.repository.FilmeRepository;
 
// >>> COMENTE [C5] <<<
@Controller
@RequestMapping("/filmes")
public class FilmeController {
 
    private final FilmeRepository repo;
 
    // >>> COMENTE [C6] <<<
    public FilmeController(FilmeRepository repo) {
        this.repo = repo;
    }
 
       // READ: lista todos os filmes ou apenas os que combinam com a busca.
    @GetMapping
    public String listar(@RequestParam(required = false) String busca, Model model) {
 
        List<Filme> filmes;
 
        // >>> COMENTE [C2] <<<
        if (busca == null || busca.isBlank()) {
            filmes = repo.findAll(Sort.by("titulo"));
        } else {
            filmes = repo.findByTituloContainingIgnoreCase(busca, Sort.by("titulo"));
        }
 
        model.addAttribute("filmes", filmes);
        model.addAttribute("busca", busca);
        return "lista";
    }

    // CREATE: abre o formulário de cadastro.
    @GetMapping("/novo")
    public String novo(Model model) {
        // >>> COMENTE [C8] <<<
        model.addAttribute("filme", new Filme());
        return "formulario";
    }
 
    // CREATE e UPDATE: recebe o formulário e salva o filme.
    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("filme") Filme filme,
            BindingResult resultado) {
 
        // >>> COMENTE [C9] <<<
        if (resultado.hasErrors()) {
            return "formulario";
        }
 
        repo.save(filme);
        return "redirect:/filmes";
    }
 
    // UPDATE: busca o filme que será editado.
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
 
        // >>> COMENTE [C10] <<<
        Optional<Filme> filme = repo.findById(id);
 
        // Se o ID não existir, volta para a listagem.
        if (filme.isEmpty()) {
            return "redirect:/filmes";
        }
 
        model.addAttribute("filme", filme.get());
        return "formulario";
    }
 
    // DELETE: exclui o filme pelo ID.
    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        // >>> COMENTE [C11] <<<
        repo.deleteById(id);
        return "redirect:/filmes";
    }
}
