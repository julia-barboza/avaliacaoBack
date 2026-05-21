package sistemaLogin.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.Evento;
import sistemaLogin.Repository.EventoRepository;

@Service
@RequiredArgsConstructor
public class EventoService {

	private final EventoRepository repository = null;

	public Evento cadastrar(Evento evento) {
		return repository.save(evento);
	}

	public List<Evento> listar() {
		return repository.findAll();
	}

	public Evento buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Evento não encontrado"));
	}

	public Evento atualizar(Long id, Evento evento) {

		Evento eventoExistente = buscarPorId(id);

		eventoExistente.setNome(evento.getNome());
		eventoExistente.setDescricao(evento.getDescricao());
		eventoExistente.setLocal(evento.getLocal());
		eventoExistente.setData(evento.getData());
		eventoExistente.setHorario(evento.getHorario());
		eventoExistente.setTipo(evento.getTipo());

		return repository.save(eventoExistente);
	}

	public void deletar(Long id) {

		Evento evento = buscarPorId(id);

		repository.delete(evento);
	}
}
