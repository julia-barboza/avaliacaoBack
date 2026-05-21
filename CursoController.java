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
import sistemaLogin.Entity.Curso;
import sistemaLogin.Service.CursoService;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CursoController {

	private final CursoService service = null;

	@PostMapping
	public Curso cadastrar(@RequestBody Curso curso) {
		return service.cadastrar(curso);
	}

	@GetMapping
	public List<Curso> listar() {
		return service.listar();
	}

	@GetMapping("/{id}")
	public Curso buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Curso atualizar(@PathVariable Long id, @RequestBody Curso curso) {

		return service.atualizar(id, curso);
	}

	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {

		service.deletar(id);

		return "Curso deletado com sucesso";
	}
}