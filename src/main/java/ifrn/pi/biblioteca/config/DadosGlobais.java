package ifrn.pi.biblioteca.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import ifrn.pi.biblioteca.models.Leitor;
import ifrn.pi.biblioteca.repositories.LeitorRepository;

@ControllerAdvice
public class DadosGlobais {

	@Autowired
	private LeitorRepository leitorRepo;

	@ModelAttribute("ehAdmin")
	public boolean ehAdmin() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		if (auth == null || auth instanceof AnonymousAuthenticationToken) {
			return false;
		}

		return auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
	}

	@ModelAttribute("nomeUsuario")
	public String nomeUsuario() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		if (auth == null || auth instanceof AnonymousAuthenticationToken) {
			return null;
		}

		return leitorRepo.findByEmail(auth.getName()).map(Leitor::getNome).orElse(auth.getName());
	}
}