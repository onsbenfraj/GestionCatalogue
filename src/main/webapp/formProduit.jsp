<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Produit</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
<div class="container mt-4">
<div class="card">
	<div class="card-header">
		<h2 class="text-danger">${empty produit ? "Ajouter" : "Modifier"} un produit</h2>
	</div>
	<div class="card-body">
		<form action="controlleur" method="post">
			<input type="hidden" name="id" value="${produit.id}">

			<div class="mb-3">
				<label class="form-label">Nom</label>
				<input type="text" name="nom" value="${produit.nom}" class="form-control" required>
			</div>
			<div class="mb-3">
				<label class="form-label">Prix</label>
				<input type="number" step="0.01" name="prix" value="${produit.prix}" class="form-control" required>
			</div>
			<div class="mb-3">
				<label class="form-label">Quantité</label>
				<input type="number" name="quantite" value="${produit.quantite}" class="form-control" required>
			</div>

			<button type="submit" class="btn btn-primary">Enregistrer</button>
			<a href="controlleur" class="btn btn-secondary">Annuler</a>
		</form>
	</div>
</div>
</div>
</body>
</html>