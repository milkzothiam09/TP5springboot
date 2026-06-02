package sn.uidt.tp5.gestionCommande.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.uidt.tp5.gestionCommande.entity.Commande;

public interface CommandeRepository extends JpaRepository<Commande,Long> {

}

