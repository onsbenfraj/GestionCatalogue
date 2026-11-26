
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des produits</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <div class="card">
        <div class="card-header d-flex justify-content-between align-items-center">
            <h2 class="text-danger">Liste des produits</h2>
                        <div>
                <a href="${pageContext.request.contextPath}/categories"
                   class="btn btn-outline-primary me-2">Gérer les catégories</a>
                <a href="${pageContext.request.contextPath}/controlleur?action=ajouter"
                   class="btn btn-success">Ajouter un produit</a>
            </div>
        </div>

        <div class="card-body">
                        <form action="${pageContext.request.contextPath}/controlleur"
                  method="get" class="d-flex mb-3">
                <input type="text" name="motCle"
                       value="<c:out value='${param.motCle}'/>"
                       class="form-control me-2"
                       placeholder="Rechercher un produit">

                <select name="categorie" class="form-select me-2">
                    <option value="">Toutes les catégories</option>
                    <c:forEach items="${categories}" var="c">
                        <option value="${c.id}"
                            ${param.categorie == c.id ? 'selected' : ''}>
                            <c:out value="${c.nom}"/>
                        </option>
                    </c:forEach>
                </select>

                <button type="submit" class="btn btn-primary">Rechercher</button>
            </form>

            <div class="table-responsive">
                <table class="table table-striped table-bordered align-middle">
                    <thead class="table-dark">
                        <tr>
                            <th>Id</th>
                            <th>Nom</th>
                            <th>Prix</th>
                            <th>Quantité</th>
                            <th>Catégorie</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${products}" var="p">
                            <tr>
                                <td><c:out value="${p.id}"/></td>
                                <td><c:out value="${p.nom}"/></td>
                                <td><c:out value="${p.prix}"/></td>
                                <td><c:out value="${p.quantite}"/></td>
                                <td><c:out value="${p.categorie.nom}"/></td>
                                <td>
                                    <c:url var="modifierUrl" value="/controlleur">
                                        <c:param name="action" value="modifier"/>
                                        <c:param name="id" value="${p.id}"/>
                                    </c:url>
                                    <a href="${modifierUrl}"
                                       class="btn btn-warning btn-sm">Modifier</a>

                                    <c:url var="supprimerUrl" value="/controlleur">
                                        <c:param name="action" value="supprimer"/>
                                        <c:param name="id" value="${p.id}"/>
                                    </c:url>
                                    <a href="${supprimerUrl}"
                                       class="btn btn-danger btn-sm">Supprimer</a>
                                </td>
                            </tr>
                        </c:forEach>

                        <c:if test="${empty products}">
                            <tr>
                                <td colspan="6" class="text-center">
                                    Aucun produit trouvé.
                                </td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
</body>
</html>
