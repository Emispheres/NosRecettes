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
        <form method="post" action="nouveau">
            <fieldset>
                <legend>Inscription</legend>
                <p>Vous pouvez vous inscrire via ce formulaire.</p>
                <label for="titre">Titre<span class="mandatory">*</span></label>
                <input type="text" id="titre" name="titre" value="<c:out value="${requestScope.article.titre}"/>" size="20" maxlength="60" />
                <span class="error">${requestScope.form.errors.titre}</span>
                <label for="contenu">Contenu<span class="mandatory">*</span></label>
                <textarea id="contenu" name="contenu" value="<c:out value="${requestScope.article.contenu}"/>"></textarea>
                <span class="error">${requestScope.form.errors.contenu}</span>
                <input type="submit" value="Envoyer" class="noLabel" />
                <p>Les champs marqués d'un <span class="mandatory">*</span> sont obligatoires.</p>
                <p class="${(empty requestScope.form.errors) ? 'success' : 'error'}">${requestScope.form.result}</p>
            </fieldset>
        </form>
    </body>
</html>
