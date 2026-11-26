package entities;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity                        // ✅ Indique à JPA que c'est une entité persistée
@Table(name = "produit")       // ✅ Lie la classe à la table "produit" en base
public class Produit {

    @Id                                                    // ✅ Clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // ✅ Auto-incrément MySQL
    private int id;
    private String nom;
    private double prix;
    private int quantite;
    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;

    public Produit() {
        super();
    }

    public Produit(int id, String nom, double prix, int quantite) {
        super();
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
    }

    public Produit(String nom, double prix, int quantite) {
        super();
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
    @Override
    public String toString() {
        return "Produit [id=" + id + ", nom=" + nom
                + ", prix=" + prix + ", quantite=" + quantite + "]";
    }
}