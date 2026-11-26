
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter un produit</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <div class="card">
        <div class="card-header">
            <h2>Ajouter un produit</h2>
        </div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/controlleur"
                  method="post">
                <input type="hidden" name="action" value="ajouter">

                <div class="mb-3">
                    <label class="form-label">Nom</label>
                    <input type="text" name="nom" class="form-control"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Prix</label>
                    <input type="number" name="prix" class="form-control"
                           step="0.01" min="0" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Quantité</label>
                    <input type="number" name="quantite" class="form-control"
                           min="0" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Catégorie</label>
                    <select name="categorie" class="form-select">
                        <option value="">-- Aucune --</option>
                        <c:forEach items="${categories}" var="c">
                            <option value="${c.id}"><c:out value="${c.nom}"/></option>
                        </c:forEach>
                    </select>
                </div>
                <button type="submit" class="btn btn-success">Enregistrer</button>
                <a href="${pageContext.request.contextPath}/controlleur"
                   class="btn btn-secondary">Annuler</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
