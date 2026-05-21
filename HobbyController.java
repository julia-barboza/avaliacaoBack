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
import sistemaLogin.Entity.Hobby;
import sistemaLogin.Service.HobbyService;

@RestController
@RequestMapping("/hobbies")
@RequiredArgsConstructor
@CrossOrigin("*")
public class HobbyController {

	private final HobbyService service = null;

	@PostMapping
	public Hobby cadastrar(@RequestBody Hobby hobby) {
		return service.cadastrar(hobby);
	}

	@GetMapping
	public List<Hobby> listar() {
		return service.listar();
	}

	@GetMapping("/{id}")
	public Hobby buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Hobby atualizar(@PathVariable Long id, @RequestBody Hobby hobby) {

		return service.atualizar(id, hobby);
	}

	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {

		service.deletar(id);

		return "Hobby deletado com sucesso";
	}
}