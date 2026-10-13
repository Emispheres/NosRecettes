<%-- 
    Document   : nouveau
    Created on : 5 oct. 2026, 14:28:54
    Author     : Guillaume Vergnaud
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Nouvelle Recette</title>
        <link rel="stylesheet" href="./assets/style/style.css">
        <link rel="stylesheet" href="./assets/style/form.css">
    </head>
    <body>
        <form method="post" action="nouvelleRecette">
            <fieldset>
                <legend>Inscription</legend>
                <p>Vous pouvez vous inscrire via ce formulaire.</p>
                <label for="titre">Titre<span class="mandatory">*</span></label>
                <input type="text" id="titre" name="titre" value="<c:out value="${requestScope.recette.titre}"/>" size="20" maxlength="60" />
                <span class="error">${requestScope.form.errors.titre}</span>
                <label for="ingredients">Ingrédients<span class="mandatory">*</span></label>
                <textarea type="text" id="ingredients" name="ingredients" value="<c:out value="${requestScope.recette.ingredients}"/>"></textarea>
                <span class="error">${requestScope.form.errors.ingredients}</span>
                <label for="difficulte">Difficulté<span class="mandatory">*</span></label>
                <input type="number" min="1" max="5" id="difficulte" name="difficulte" value="<c:out value="${requestScope.recette.difficulte}"/>" />
                <span class="error">${requestScope.form.errors.difficulte}</span>
                
                <label for="description">Description<span class="mandatory">*</span></label>
                <textarea type="text" id="description" name="description" value="<c:out value="${requestScope.recette.description}"/>"></textarea>
                <span class="error">${requestScope.form.errors.description}</span>
                
                <label for="photo">Photo<span class="mandatory">*</span></label>
                <input type="text" id="photo" name="photo" value="<c:out value="${requestScope.recette.photo}"/>" size="20" maxlength="60" />
                <span class="error">${requestScope.form.errors.photo}</span>
                
                
                <input type="submit" value="Envoyer" class="noLabel" />
                <p>Les champs marqués d'un <span class="mandatory">*</span> sont obligatoires.</p>
                <p class="${(empty requestScope.form.errors) ? 'success' : 'error'}">${requestScope.form.result}</p>
            </fieldset>
        </form>
    </body>
</html>
