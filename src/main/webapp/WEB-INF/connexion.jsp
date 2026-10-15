<%-- 
    Document   : connexion
    Created on : 1 oct. 2026, 13:41:33
    Author     : Guillaume Vergnaud
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Connexion</title>
        <link rel="stylesheet" href=<c:out value="./assets/style/style.css"/>">
        <link rel="stylesheet" href="./assets/style/form.css">
    </head>
    <body>
        <form method="post" action="connexion">
            <fieldset>
                <legend>Connexion</legend>
                <p>Vous pouvez vous connecter via ce formulaire.</p>
                <label for="email">Adresse email <span
                        class="mandatory">*</span></label>
                <input type="email" id="email" name="email" value="<c:out value="${requestScope.user.email}"/>" size="20" maxlength="60" />
                <span class="error">${requestScope.form.errors.email}</span>
                <br /><label for="mdp">Mot de passe <span class="mandatory">*</span></label>
                <input type="password" id="mdp" name="mdp" value="" size="20" maxlength="20" />
                <span class="error">${requestScope.form.errors.password}</span>
                <br /><input type="submit" value="Connexion" class="noLabel" />
                <p class="${empty requestScope.form.errors ? 'success' : 'error'}">${requestScope.form.result}</p>
            </fieldset>
        </form>
    </body>
</html>
