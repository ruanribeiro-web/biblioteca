package ifrn.pi.biblioteca.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import ifrn.pi.biblioteca.models.Emprestimo;
import ifrn.pi.biblioteca.models.Livro;
import ifrn.pi.biblioteca.repositories.EmprestimoRepository;
import ifrn.pi.biblioteca.repositories.LeitorRepository;
import ifrn.pi.biblioteca.repositories.LivroRepository;

@Controller
@RequestMapping("/emprestimos")
public class EmprestimosController {

    @Autowired
    private EmprestimoRepository er;

    @Autowired
    private LivroRepository lr;

    @Autowired
    private LeitorRepository leitorRepo;

    @GetMapping("/form")
    public ModelAndView form() {
        ModelAndView mv = new ModelAndView("emprestimos/formEmprestimo");
        Emprestimo emp = new Emprestimo();
        emp.setDataEmprestimo(LocalDate.now());
        emp.setDataDevolucaoPrevista(LocalDate.now().plusDays(7));
        
        mv.addObject("emprestimo", emp);
        mv.addObject("livrosDisponiveis", lr.findByDisponivelTrue());
        mv.addObject("leitores", leitorRepo.findAll());
        return mv;
    }

    @PostMapping
    public String registrarEmprestimo(Emprestimo emprestimo) {
        Optional<Livro> livroOpt = lr.findById(emprestimo.getLivro().getId());
        if (livroOpt.isPresent()) {
            Livro livro = livroOpt.get();
            livro.setDisponivel(false);
            lr.save(livro);
            
            emprestimo.setLivro(livro);
            emprestimo.setDevolvido(false);
            er.save(emprestimo);
        }
        return "redirect:/emprestimos";
    }

    @GetMapping
    public ModelAndView listar() {
        List<Emprestimo> emprestimos = er.findAll();
        ModelAndView mv = new ModelAndView("emprestimos/lista");
        mv.addObject("emprestimos", emprestimos);
        return mv;
    }

    @GetMapping("/{id}/devolver")
    public String registrarDevolucao(@PathVariable Long id) {
        Optional<Emprestimo> opt = er.findById(id);
        if (opt.isPresent()) {
            Emprestimo emp = opt.get();
            emp.setDevolvido(true);
            er.save(emp);

            Livro livro = emp.getLivro();
            livro.setDisponivel(true);
            lr.save(livro);
        }
        return "redirect:/emprestimos";
    }
}