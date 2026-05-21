package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.Hobby;
import sistemaLogin.Repository.HobbyRepository;

@Service
@RequiredArgsConstructor
public class HobbyService {

	private final HobbyRepository repository = null;

	public Hobby cadastrar(Hobby hobby) {
		return repository.save(hobby);
	}

	public List<Hobby> listar() {
		return repository.findAll();
	}

	public Hobby buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Hobby não encontrado"));
	}

	public Hobby atualizar(Long id, Hobby hobby) {

		Hobby hobbyExistente = buscarPorId(id);

		hobbyExistente.setNome(hobby.getNome());
		hobbyExistente.setCategoria(hobby.getCategoria());
		hobbyExistente.setPlataforma(hobby.getPlataforma());
		hobbyExistente.setTempoSemanal(hobby.getTempoSemanal());
		hobbyExistente.setNivelHabilidade(hobby.getNivelHabilidade());
		hobbyExistente.setStatus(hobby.getStatus());

		return repository.save(hobbyExistente);
	}

	public void deletar(Long id) {

		Hobby hobby = buscarPorId(id);

		repository.delete(hobby);
	}
}