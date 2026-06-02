package sn.uidt.tp5.gestionCommande.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.uidt.tp5.gestionCommande.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {


}
