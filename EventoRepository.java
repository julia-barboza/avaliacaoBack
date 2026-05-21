package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {

}