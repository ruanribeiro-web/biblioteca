package ifrn.pi.biblioteca.controllers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import ifrn.pi.biblioteca.models.Leitor;
import ifrn.pi.biblioteca.models.Perfil;
import ifrn.pi.biblioteca.repositories.LeitorRepository;

@Controller
@RequestMapping("/leitores")
public class LeitoresController {

    @Autowired
    private LeitorRepository leitorRepo;

    @Autowired
    private PasswordEncoder encoder;

    @GetMapping("/form")
    public ModelAndView form(Leitor leitor) {
        ModelAndView mv = new ModelAndView("leitores/formLeitor");
        mv.addObject("leitor", leitor);
        return mv;
    }

    @PostMapping
    public ModelAndView salvar(Leitor leitor) {

        Optional<Leitor> mesmoEmail = leitorRepo.findByEmail(leitor.getEmail());

        if (mesmoEmail.isPresent() && !mesmoEmail.get().getId().equals(leitor.getId())) {
            ModelAndView mv = new ModelAndView("leitores/formLeitor");
            mv.addObject("leitor", leitor);
            mv.addObject("erro", "Já existe um leitor com esse e-mail.");
            return mv;
        }

        boolean senhaVazia = leitor.getSenha() == null || leitor.getSenha().isBlank();

        if (leitor.getId() != null && senhaVazia) {
            leitorRepo.findById(leitor.getId()).ifPresent(existente -> leitor.setSenha(existente.getSenha()));
        } else if (!senhaVazia) {
            leitor.setSenha(encoder.encode(leitor.getSenha()));
        }

        if (leitor.getPerfil() == null) {
            leitor.setPerfil(Perfil.LEITOR);
        }

        leitorRepo.save(leitor);
        return new ModelAndView("redirect:/leitores");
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
    public String apagar(@PathVariable Long id, Authentication authentication) {
        Optional<Leitor> opt = leitorRepo.findById(id);
        if (opt.isPresent() && !opt.get().getEmail().equals(authentication.getName())) {
            leitorRepo.delete(opt.get());
        }
        return "redirect:/leitores";
    }
}