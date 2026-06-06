package sn.uidt.tp5.gestionCommande.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.uidt.tp5.gestionCommande.entity.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

}
