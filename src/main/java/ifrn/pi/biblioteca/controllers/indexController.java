package ifrn.pi.biblioteca.controllers;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ifrn.pi.biblioteca.models.Livro;
import ifrn.pi.biblioteca.repositories.LivroRepository;

@Controller
public class indexController {

	private final LivroRepository livroRepository;

	public indexController(LivroRepository livroRepository) {
		this.livroRepository = livroRepository;
	}

	@GetMapping("/")
	public String index(Model model) {
		List<Livro> livros = livroRepository.findAll();

		List<Livro> livrosDestaque = livros.isEmpty()
				? Collections.emptyList()
				: livros.subList(0, Math.min(6, livros.size()));

		model.addAttribute("livrosDestaque", livrosDestaque);
		return "index";
	}
}