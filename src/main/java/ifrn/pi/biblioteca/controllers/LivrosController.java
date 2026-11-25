package ifrn.pi.biblioteca.controllers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import ifrn.pi.biblioteca.models.Livro;
import ifrn.pi.biblioteca.repositories.LivroRepository;

@Controller
@RequestMapping("/livros")
public class LivrosController {

    @Autowired
    private LivroRepository lr;

    @GetMapping("/form")
    public ModelAndView form(Livro livro) {
        ModelAndView mv = new ModelAndView("livros/formLivro");
        mv.addObject("livro", livro);
        return mv;
    }

    @PostMapping
    public String salvar(Livro livro) {
        lr.save(livro);
        return "redirect:/livros";
    }

    @GetMapping
    public ModelAndView listar(@RequestParam(required = false) String busca) {
        List<Livro> livros;
        if (busca != null && !busca.isEmpty()) {
            livros = lr.findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(busca, busca);
        } else {
            livros = lr.findAll();
        }
        ModelAndView mv = new ModelAndView("livros/lista");
        mv.addObject("livros", livros);
        mv.addObject("busca", busca);
        return mv;
    }

    @GetMapping("/{id}/selecionar")
    public ModelAndView selecionarLivro(@PathVariable Long id) {
        ModelAndView md = new ModelAndView();
        Optional<Livro> opt = lr.findById(id);
        if (opt.isEmpty()) {
            md.setViewName("redirect:/livros");
            return md;
        }
        md.setViewName("livros/formLivro");
        md.addObject("livro", opt.get());
        return md;
    }

    @GetMapping("/{id}/remover")
    public String apagarLivro(@PathVariable Long id) {
        Optional<Livro> opt = lr.findById(id);
        if (opt.isPresent()) {
            lr.delete(opt.get());
        }
        return "redirect:/livros";
    }
}