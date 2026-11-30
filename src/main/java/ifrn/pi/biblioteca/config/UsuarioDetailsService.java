package ifrn.pi.biblioteca.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import ifrn.pi.biblioteca.models.Leitor;
import ifrn.pi.biblioteca.models.Perfil;
import ifrn.pi.biblioteca.repositories.LeitorRepository;

@Service
public class UsuarioDetailsService implements UserDetailsService {

	@Autowired
	private LeitorRepository leitorRepo;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

		Leitor leitor = leitorRepo.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Leitor não encontrado"));

		if (leitor.getSenha() == null) {
			throw new UsernameNotFoundException("Esse leitor ainda não tem senha cadastrada");
		}

		Perfil perfil = leitor.getPerfil() != null ? leitor.getPerfil() : Perfil.LEITOR;

		return User.withUsername(leitor.getEmail())
				.password(leitor.getSenha())
				.roles(perfil.name())
				.build();
	}
}