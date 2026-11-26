package web;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.IServiceProduit;
import DAO.ServiceProduit;
import entities.Categorie;
import entities.Produit;

@WebServlet("/controlleur")
public class controlleur extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private IServiceProduit sp;

    @Override
    public void init() throws ServletException {
        super.init();
        sp = new ServiceProduit();
    }

    // Lit le paramètre "categorie" : retourne null si vide
    private Integer lireCategorie(HttpServletRequest request) {
        String c = request.getParameter("categorie");
        if (c == null || c.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(c);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        // La liste des catégories sert à toutes les pages
        request.setAttribute("categories", sp.getAllCategories());

        if ("ajouter".equals(action) || "nouveau".equals(action)) {
            request.getRequestDispatcher("ajouter.jsp")
                   .forward(request, response);

        } else if ("modifier".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                Produit p = sp.getProduct(id);
                if (p == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND,
                                       "Produit introuvable");
                    return;
                }
                request.setAttribute("produit", p);
                request.getRequestDispatcher("modifier.jsp")
                       .forward(request, response);
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                                   "Identifiant invalide");
            }

        } else if ("supprimer".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                Produit p = sp.getProduct(id);
                if (p == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND,
                                       "Produit introuvable");
                    return;
                }
                request.setAttribute("produit", p);
                request.getRequestDispatcher("supprimer.jsp")
                       .forward(request, response);
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                                   "Identifiant invalide");
            }

        } else {
            String mc = request.getParameter("motCle");
            Integer idCat = lireCategorie(request);
            request.setAttribute("products", sp.searchProducts(mc, idCat));
            request.getRequestDispatcher("acceuil.jsp")
                   .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        try {
            if ("confirmerSuppression".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                sp.deleteProduct(id);

            } else if ("ajouter".equals(action)
                    || "modifier".equals(action)) {

                Produit p = new Produit();
                p.setNom(request.getParameter("nom"));
                p.setPrix(Double.parseDouble(request.getParameter("prix")));
                p.setQuantite(Integer.parseInt(
                    request.getParameter("quantite")));

                Integer idCat = lireCategorie(request);
                if (idCat != null) {
                    Categorie c = new Categorie();
                    c.setId(idCat);
                    p.setCategorie(c);
                }

                if ("ajouter".equals(action)) {
                    sp.addProduct(p);
                } else {
                    int id = Integer.parseInt(request.getParameter("id"));
                    sp.updateProduct(id, p);
                }

            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                                   "Action inconnue");
                return;
            }

            response.sendRedirect(request.getContextPath() + "/controlleur");

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                               "Identifiant, prix ou quantité invalide");
        }
    }
}