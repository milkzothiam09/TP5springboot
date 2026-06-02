package sn.uidt.tp5.gestionCommande.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.uidt.tp5.gestionCommande.dto.LigneCommandeRequest;
import sn.uidt.tp5.gestionCommande.entity.*;
import sn.uidt.tp5.gestionCommande.repository.ClientRepository;
import sn.uidt.tp5.gestionCommande.repository.CommandeRepository;
import sn.uidt.tp5.gestionCommande.repository.LigneCommandeRepository;
import sn.uidt.tp5.gestionCommande.repository.ProduitRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommandeService {
     private final CommandeRepository commandeRepository;
     private final ProduitRepository produitRepository;
     private final ClientRepository clientRepository;
     private final LigneCommandeRepository  ligneCommandeRepository;

    public Commande creerCommande(Long clientId, List<LigneCommandeRequest> lignes){

        //Vérifier que le client existe
        Client client1 = clientRepository.findById(clientId).orElseThrow(IllegalArgumentException::new);
        List<Produit> produits = produitRepository.findAll();
        Commande commande = new Commande();

        for(LigneCommandeRequest ligneCommandeRequest : lignes){

            //Vérifier que le produit existe
            Produit produit1 = produitRepository.findById(ligneCommandeRequest.idProduit()).orElseThrow(()->new RuntimeException("Produit introuvable"+ligneCommandeRequest.idProduit()));

            // Vérifier la disponibilité du stock pour chaque produit
            if(ligneCommandeRequest.quantite() > produit1.getStockDisponible()){
                throw new RuntimeException("Quantité Insuffisante");
            }

            // Mettre à jour le stock (diminution)
            produit1.setStockDisponible(produit1.getStockDisponible() - ligneCommandeRequest.quantite());
            produitRepository.save(produit1);


            //Calculer le prix unitaire à partir du produit
            LigneCommande ligne = new LigneCommande();
            ligne.setProduit(produit1);
            ligne.setCommande(commande);
            ligne.setPrixUnitaire(produit1.getPrix());

            ligneCommandeRepository.save(ligne);

            //  Créer la commande avec statut EN_ATTENTE
            commande.setStatut(StatutCommande.EN_ATTENTE);

        }

    }


    public Commande getCommande(Long id){}

    public List<Commande> getCommandesParClient(Long clientId){}


    public Commande validerCommande(Long commandeId){}

    public Commande expedierCommande(Long commandeId){}

    public Commande livrerCommande(Long commandeId){}

    public double calculerTotalCommande(Long commandeId){}

    public boolean verifierDisponibiliteStock(Produit produit, int quantiteDemandee){}
}
