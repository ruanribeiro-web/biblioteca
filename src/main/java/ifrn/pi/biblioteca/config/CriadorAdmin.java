package ifrn.pi.biblioteca.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import ifrn.pi.biblioteca.models.Leitor;
import ifrn.pi.biblioteca.models.Perfil;
import ifrn.pi.biblioteca.repositories.LeitorRepository;

@Component
public class CriadorAdmin implements CommandLineRunner {

	@Autowired
	private LeitorRepository leitorRepo;

	@Autowired
	private PasswordEncoder encoder;

	@Override
	public void run(String... args) {

		if (!leitorRepo.existsByPerfil(Perfil.ADMIN)) {
			Leitor admin = new Leitor();
			admin.setNome("Administrador");
			admin.setEmail("admin@biblioteca.com");
			admin.setCpf("000.000.000-00");
			admin.setSenha(encoder.encode("admin123"));
			admin.setPerfil(Perfil.ADMIN);
			leitorRepo.save(admin);
		}
	}
}