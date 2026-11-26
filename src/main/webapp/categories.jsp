<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des catégories</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <div class="card">
        <div class="card-header d-flex justify-content-between align-items-center">
            <h2 class="text-danger">Gestion des catégories</h2>
            <a href="${pageContext.request.contextPath}/controlleur"
               class="btn btn-secondary">Retour aux produits</a>
        </div>

        <div class="card-body">

            <%-- Formulaire : ajout OU modification --%>
            <form action="${pageContext.request.contextPath}/categories"
                  method="post" class="d-flex mb-4">
                <input type="hidden" name="action"
                       value="${empty categorieEdit ? 'ajouter' : 'modifier'}">
                <input type="hidden" name="id"
                       value="<c:out value='${categorieEdit.id}'/>">

                <input type="text" name="nom" class="form-control me-2"
                       placeholder="Nom de la catégorie"
                       value="<c:out value='${categorieEdit.nom}'/>" required>

                <button type="submit"
                        class="btn ${empty categorieEdit ? 'btn-success' : 'btn-warning'}">
                    ${empty categorieEdit ? 'Ajouter' : 'Enregistrer'}
                </button>

                <c:if test="${not empty categorieEdit}">
                    <a href="${pageContext.request.contextPath}/categories"
                       class="btn btn-secondary ms-2">Annuler</a>
                </c:if>
            </form>

            <table class="table table-striped table-bordered align-middle">
                <thead class="table-dark">
                    <tr>
                        <th>Id</th>
                        <th>Nom</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${categories}" var="cat">
                        <tr>
                            <td><c:out value="${cat.id}"/></td>
                            <td><c:out value="${cat.nom}"/></td>
                            <td class="d-flex gap-2">
                                <a href="${pageContext.request.contextPath}/categories?action=modifier&id=${cat.id}"
                                   class="btn btn-warning btn-sm">Modifier</a>

                                <form action="${pageContext.request.contextPath}/categories"
                                      method="post"
                                      onsubmit="return confirm('Supprimer cette catégorie ? Les produits associés resteront sans catégorie.');">
                                    <input type="hidden" name="action" value="supprimer">
                                    <input type="hidden" name="id" value="${cat.id}">
                                    <button type="submit" class="btn btn-danger btn-sm">Supprimer</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty categories}">
                        <tr>
                            <td colspan="3" class="text-center">Aucune catégorie.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>