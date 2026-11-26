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

@WebServlet("/categories")
public class CategorieControlleur extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private IServiceProduit sp;

    @Override
    public void init() throws ServletException {
        super.init();
        sp = new ServiceProduit();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Clic sur "Modifier" : on charge la catégorie à modifier
        if ("modifier".equals(request.getParameter("action"))) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("categorieEdit", sp.getCategorie(id));
            } catch (NumberFormatException e) {
                // on ignore, on affiche simplement la liste
            }
        }

        request.setAttribute("categories", sp.getAllCategories());
        request.getRequestDispatcher("categories.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        String nom = request.getParameter("nom");

        try {
            if ("ajouter".equals(action)) {
                if (nom != null && !nom.trim().isEmpty()) {
                    sp.addCategorie(new Categorie(nom.trim()));
                }
            } else if ("modifier".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                if (nom != null && !nom.trim().isEmpty()) {
                    sp.updateCategorie(id, nom.trim());
                }
            } else if ("supprimer".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                sp.deleteCategorie(id);
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Identifiant invalide");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/categories");
    }
}