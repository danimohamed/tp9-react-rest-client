package ma.emsi.banque.repository;

import ma.emsi.banque.entity.Compte;
import ma.emsi.banque.entity.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteRepository extends JpaRepository<Compte, Long> {

    List<Compte> findByType(TypeCompte type);

    List<Compte> findBySoldeGreaterThan(double solde);
}
