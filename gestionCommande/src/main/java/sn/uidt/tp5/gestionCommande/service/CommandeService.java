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
<<<<<<< HEAD
    private final CommandeRepository commandeRepository;
    private final ProduitRepository produitRepository;
    private final ClientRepository clientRepository;
    private final LigneCommandeRepository  ligneCommandeRepository;
=======
     private final CommandeRepository commandeRepository;
     private final ProduitRepository produitRepository;
     private final ClientRepository clientRepository;
     private final LigneCommandeRepository  ligneCommandeRepository;
>>>>>>> 5f52e88b125337d4976c5349580993c42922f0a2

    public Commande creerCommande(Long clientId, List<LigneCommandeRequest> lignes){

        //Vérifier que le client existe
        Client client1 = clientRepository.findById(clientId).orElseThrow(IllegalArgumentException::new);
        List<Produit> produits = produitRepository.findAll();
        Commande commande = new Commande();

        for(LigneCommandeRequest ligneCommandeRequest : lignes){
<<<<<<< HEAD
=======

>>>>>>> 5f52e88b125337d4976c5349580993c42922f0a2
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
<<<<<<< HEAD
        }
    }

    // récuperer une commande
    public Commande getCommande(Long id){
        return commandeRepository.findById(id).orElseThrow(() -> new RuntimeException("Commande introuvable"));

    }

    // récuperer toutes les commandes d'un client donné
    public List<Commande> getCommandesParClient(Long clientId){
        return commandeRepository.findByClientId(clientId);
    }

    //Permet de valider une commane
    public Commande validerCommande(Long commandeId){

        Commande commande = commandeRepository.findById(commandeId).orElseThrow(() -> new RuntimeException("Commande introuvable"));
        commande.setStatut(StatutCommande.CONFIRMEE);
        return commandeRepository.save(commande);

    }

    // Permet d'expédier la commande
    public Commande expedierCommande(Long commandeId){

        Commande commande = commandeRepository.findById(commandeId).orElseThrow(() -> new RuntimeException("Commande introuvable"));
        commande.setStatut(StatutCommande.EXPEDIEE);
        return commandeRepository.save(commande);


    }

    // Permet la livraison si la commande existe sinon "Introuvable"
    public Commande livrerCommande(Long commandeId){

        Commande commande = commandeRepository.findById(commandeId).orElseThrow(() -> new RuntimeException("Commande introuvable"));
        commande.setStatut(StatutCommande.LIVREE);
        return commandeRepository.save(commande);

    }

    //Calcule le total des commandes
    public double calculerTotalCommande(Long commandeId){

        Commande commande = commandeRepository.findById(commandeId).orElseThrow(() -> new RuntimeException("Commande introuvable"));

        double total = 0;
        for(LigneCommande ligne : commande.getLignes()){
            total += ligne.getPrixUnitaire() * ligne.getQuantite();
        }
        return total;


        }


    }


<<<<<<< HEAD
    // Retourne booléen lorsque c'est vrai ou faux
    public boolean verifierDisponibiliteStock(Produit produit, int quantiteDemandee){

        return produit.getStockDisponible() >= quantiteDemandee;

    }
}
=======
    public Commande getCommande(Long id){}

    public List<Commande> getCommandesParClient(Long clientId){}


    public Commande validerCommande(Long commandeId){}

    public Commande expedierCommande(Long commandeId){}

    public Commande livrerCommande(Long commandeId){}

    public double calculerTotalCommande(Long commandeId){}

    public boolean verifierDisponibiliteStock(Produit produit, int quantiteDemandee){}
}
>>>>>>> 5f52e88b125337d4976c5349580993c42922f0a2
