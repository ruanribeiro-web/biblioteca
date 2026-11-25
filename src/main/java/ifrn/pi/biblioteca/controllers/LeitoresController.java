package ifrn.pi.biblioteca.controllers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import ifrn.pi.biblioteca.models.Leitor;
import ifrn.pi.biblioteca.repositories.LeitorRepository;

@Controller
@RequestMapping("/leitores")
public class LeitoresController {

    @Autowired
    private LeitorRepository leitorRepo;

    @GetMapping("/form")
    public ModelAndView form(Leitor leitor) {
        ModelAndView mv = new ModelAndView("leitores/formLeitor");
        mv.addObject("leitor", leitor);
        return mv;
    }

    @PostMapping
    public String salvar(Leitor leitor) {
        leitorRepo.save(leitor);
        return "redirect:/leitores";
    }

    @GetMapping
    public ModelAndView listar() {
        List<Leitor> leitores = leitorRepo.findAll();
        ModelAndView mv = new ModelAndView("leitores/lista");
        mv.addObject("leitores", leitores);
        return mv;
    }

    @GetMapping("/{id}/selecionar")
    public ModelAndView selecionar(@PathVariable Long id) {
        ModelAndView md = new ModelAndView();
        Optional<Leitor> opt = leitorRepo.findById(id);
        if (opt.isEmpty()) {
            md.setViewName("redirect:/leitores");
            return md;
        }
        md.setViewName("leitores/formLeitor");
        md.addObject("leitor", opt.get());
        return md;
    }

    @GetMapping("/{id}/remover")
    public String apagar(@PathVariable Long id) {
        Optional<Leitor> opt = leitorRepo.findById(id);
        if (opt.isPresent()) {
            leitorRepo.delete(opt.get());
        }
        return "redirect:/leitores";
    }
}