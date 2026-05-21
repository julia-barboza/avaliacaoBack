package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.Hobby;

public interface HobbyRepository extends JpaRepository<Hobby, Long> {

}