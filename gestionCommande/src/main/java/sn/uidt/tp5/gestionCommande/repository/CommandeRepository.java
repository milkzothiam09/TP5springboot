package sn.uidt.tp5.gestionCommande.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.uidt.tp5.gestionCommande.entity.Commande;

<<<<<<< HEAD
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande,Long> {

    List<Commande> findByClientId(Long clientId);
=======
public interface CommandeRepository extends JpaRepository<Commande,Long> {

>>>>>>> 5f52e88b125337d4976c5349580993c42922f0a2
}

