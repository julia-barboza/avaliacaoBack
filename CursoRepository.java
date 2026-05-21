package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {

}