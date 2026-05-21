package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}