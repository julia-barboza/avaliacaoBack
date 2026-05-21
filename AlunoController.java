package sistemaLogin.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.Aluno;
import sistemaLogin.Service.AlunoService;

@RestController
@RequestMapping("/aluno")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AlunoController {

	private final AlunoService alunoService;

	@PostMapping
	public Aluno cadastrar(@RequestBody Aluno aluno) {
		return alunoService.cadastrar(aluno);
	}

	@GetMapping
	public List<Aluno> listar() {
		return alunoService.listar();
	}

	@GetMapping("/{id}")
	public Aluno buscarPorId(@PathVariable Long id) {
		return alunoService.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Aluno atualizar(@PathVariable Long id, @RequestBody Aluno aluno) {
		return alunoService.atualizar(id, aluno);
	}

	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		alunoService.deletar(id);

		return "Aluno deletado com sucesso";
	}


}