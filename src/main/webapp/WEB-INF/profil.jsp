<%-- 
    Document   : profil
    Created on : 1 oct. 2026, 16:07:46
    Author     : Guillaume Vergnaud
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Profil</title>
        <link rel="stylesheet" href="./assets/style/style.css">
        <link rel="stylesheet" href="./assets/style/form.css">
    </head>
    <body>
        <h1>Page de profil</h1>
        <p>Utilisateur : <c:out value="${sessionScope.utilisateur.email}"/></p>

        <h2>Mes recettes</h2>
        <c:if test="${empty requestScope.mesRecettes}">
            <p>Vous n'avez pas encore publié de recette.</p>
        </c:if>
        <c:forEach items="${requestScope.mesRecettes}" var="recette">
            <%@ include file="/WEB-INF/jspf/lesrecettes.jspf" %>
        </c:forEach>
        <p><a href="<c:url value='/nouvelleRecette'/>">Créer une nouvelle recette</a></p>

        <form method="post" action="profil">
            <fieldset>
                <legend>Changement de mot de passe</legend>
                <label for="currentPassword">Mot de passe actuel</label>
                <input type="password" id="currentPassword" name="currentPassword" value="" size="20" maxlength="20" />
                <span class="error">${requestScope.form.errors.currentPassword}</span>
                <br>
                <label for="newPassword">Nouveau mot de passe</label>
                <input type="password" id="newPassword" name="newPassword" value="" size="20" maxlength="20" />
                <span class="error">${requestScope.form.errors.newPassword}</span>
                <br>
                <label for="newPasswordConf">Confirmer nouveau mot de passe</label>
                <input type="password" id="newPasswordConf" name="newPasswordConf" value="" size="20" maxlength="20" />
                <br /><input type="submit" value="Valider" class="noLabel" />
                <p class="${empty requestScope.form.errors ? 'success' : 'error'}">${requestScope.form.result}</p>
            </fieldset>
        </form>
    </body>
</html>