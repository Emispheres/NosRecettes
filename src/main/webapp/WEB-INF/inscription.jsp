<%-- 
    Document   : inscription
    Created on : 1 oct. 2026, 09:38:14
    Author     : Guillaume Vergnaud
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Inscription</title>
        <link rel="stylesheet" href="./assets/style/style.css">
        <link rel="stylesheet" href="./assets/style/form.css">
    </head>
    <body>
        <form method="post" action="inscription">
            <fieldset>
                <legend>Inscription</legend>
                <p>Vous pouvez vous inscrire via ce formulaire.</p>
                <label for="email">Adresse email <span class="mandatory">*</span></label>
                <input type="email" id="email" name="email" value="<c:out value="${requestScope.user.email}"/>" size="20" maxlength="60" />
                <span class="error">${requestScope.form.errors.email}</span>
                <br />
                <label for="password">Mot de passe <span class="mandatory">*</span></label>
                <input type="password" id="password" name="password" value="" size="20" maxlength="20" />
                <span class="error">${requestScope.form.errors.password}</span>
                <br />
                <label for="confirm">Confirmation <span class="mandatory">*</span></label>
                <input type="password" id="confirm" name="confirm" value="" size="20" maxlength="20" />
                <br />
                <label for="username">Nom d'utilisateur</label>
                <input type="text" id="username" name="username" value="<c:out value="${requestScope.user.name}"/>" size="20" maxlength="20" />
                <span class="error">${requestScope.form.errors.name}</span>
                <br />
                <input type="submit" value="Inscription" class="noLabel" />
                <p>Les champs marqués d'un <span class="mandatory">*</span> sont obligatoires.</p>
                <p class="${(empty requestScope.form.errors) ? 'success' : 'error'}">${requestScope.form.result}</p>
            </fieldset>
        </form>
    </body>

</html>
