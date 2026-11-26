
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Supprimer un produit</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <div class="card border-danger">
        <div class="card-header bg-danger text-white">
            <h2>Confirmation de suppression</h2>
        </div>
        <div class="card-body">
            <p>Voulez-vous vraiment supprimer ce produit ?</p>

            <p><strong>Id :</strong> <c:out value="${produit.id}"/></p>
            <p><strong>Nom :</strong> <c:out value="${produit.nom}"/></p>
            <p><strong>Prix :</strong> <c:out value="${produit.prix}"/></p>
            <p><strong>Quantité :</strong> <c:out value="${produit.quantite}"/></p>

            <form action="${pageContext.request.contextPath}/controlleur"
                  method="post">
                <input type="hidden" name="action" value="confirmerSuppression">
                <input type="hidden" name="id"
                       value="<c:out value='${produit.id}'/>">

                <button type="submit" class="btn btn-danger">
                    Oui, supprimer
                </button>

                <a href="${pageContext.request.contextPath}/controlleur"
                   class="btn btn-secondary">Annuler</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
