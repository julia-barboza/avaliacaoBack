package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.Curso;
import sistemaLogin.Repository.CursoRepository;

@Service
@RequiredArgsConstructor
public class CursoService {

	private final CursoRepository repository = null;

	public Curso cadastrar(Curso curso) {
		return repository.save(curso);
	}

	public List<Curso> listar() {
		return repository.findAll();
	}

	public Curso buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Curso não encontrado"));
	}

	public Curso atualizar(Long id, Curso curso) {

		Curso cursoExistente = buscarPorId(id);

		cursoExistente.setNome(curso.getNome());
		cursoExistente.setInstituicao(curso.getInstituicao());
		cursoExistente.setCargaHoraria(curso.getCargaHoraria());
		cursoExistente.setArea(curso.getArea());
		cursoExistente.setNivel(curso.getNivel());
		cursoExistente.setStatus(curso.getStatus());

		return repository.save(cursoExistente);
	}

	public void deletar(Long id) {

		Curso curso = buscarPorId(id);

		repository.delete(curso);
	}
}