package DAO;

import java.util.List;
import entities.Categorie;
import entities.Produit;


public interface IServiceProduit {

    void addProduct(Produit p);

    void deleteProduct(int id);

    void updateProduct(int id, Produit p);

    Produit getProduct(int id);

    List<Produit> getAllProducts();

    List<Produit> getProductsByMC(String mc);
    List<Categorie> getAllCategories();

    List<Produit> searchProducts(String mc, Integer idCategorie);
    Categorie getCategorie(int id);

    void addCategorie(Categorie c);

    void updateCategorie(int id, String nom);

    void deleteCategorie(int id);

}