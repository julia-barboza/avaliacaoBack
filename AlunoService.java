package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.Aluno;
import sistemaLogin.Repository.AlunoRepository;

@Service
@RequiredArgsConstructor
public class AlunoService {

	private final AlunoRepository alunoRepository = null;

	public Aluno cadastrar(Aluno aluno) {
		return alunoRepository.save(aluno);
	}

	public List<Aluno> listar() {
		return alunoRepository.findAll();
	}

	public Aluno buscarPorId(Long id) {
		return alunoRepository.findById(id).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
	}

	public Aluno atualizar(Long id, Aluno aluno) {
		Aluno alunoExistente = buscarPorId(id);

		alunoExistente.setNome(aluno.getNome());
		alunoExistente.setIdade(aluno.getIdade());
		alunoExistente.setEmail(aluno.getEmail());
		alunoExistente.setTelefone(aluno.getTelefone());
		alunoExistente.setTurma(aluno.getTurma());
		alunoExistente.setStatus(aluno.getStatus());

		return alunoRepository.save(alunoExistente);
	}

	public void deletar(Long id) {
		Aluno aluno = buscarPorId(id);

		alunoRepository.delete(aluno);
	}
}