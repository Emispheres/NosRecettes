<%-- 
    Document   : profil
    Page de profil (accès réservé aux connectés par ConnexionFilter) :
    mes recettes avec leur score, changement de mot de passe, désinscription.
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Mon profil - Les Meilleures Recettes</title>
        <link rel="stylesheet" href="<c:url value='/assets/style/style.css'/>">
    </head>
    <body>

        <main class="conteneur">
            <h1>Mon profil</h1>
            <p>Connecté en tant que <strong><c:out value="${sessionScope.utilisateur.email}"/></strong></p>

            <section>
                <div class="titre-section">
                    <h2>Mes recettes</h2>
                    <a class="bouton" href="<c:url value='/nouvelleRecette'/>">+ Proposer une recette</a>
                </div>
                <c:choose>
                    <c:when test="${empty requestScope.mesRecettes}">
                        <p class="vide">Vous n'avez pas encore proposé de recette.</p>
                    </c:when>
                    <c:otherwise>
                        <div class="grille">
                            <c:forEach items="${requestScope.mesRecettes}" var="recette">
                                <%@include file="/WEB-INF/jspf/lesrecettes.jspf"%>
                            </c:forEach>
                        </div>
                    </c:otherwise>
                </c:choose>
            </section>

            <section class="profil-colonnes">
                <form class="formulaire" method="post" action="<c:url value='/profil'/>">
                    <h2>Changer mon mot de passe</h2>

                    <div class="champ">
                        <label for="currentPassword">Mot de passe actuel</label>
                        <input type="password" id="currentPassword" name="currentPassword" maxlength="20">
                        <span class="error">${requestScope.form.errors.currentPassword}</span>
                    </div>

                    <div class="champ">
                        <label for="newPassword">Nouveau mot de passe</label>
                        <input type="password" id="newPassword" name="newPassword" maxlength="20">
                        <span class="error">${requestScope.form.errors.newPassword}</span>
                    </div>

                    <div class="champ">
                        <label for="newPasswordConf">Confirmer le nouveau mot de passe</label>
                        <input type="password" id="newPasswordConf" name="newPasswordConf" maxlength="20">
                    </div>

                    <button type="submit" class="bouton">Valider</button>

                    <c:if test="${!empty requestScope.form}">
                        <p class="message ${empty requestScope.form.errors ? 'success' : 'error'}"><c:out value="${requestScope.form.result}"/></p>
                    </c:if>
                </form>

                <%-- L'administrateur ne peut pas se désinscrire --%>
                <c:if test="${sessionScope.utilisateur.statut.name() != 'ADMIN'}">
                    <form class="formulaire formulaire-danger" method="post" action="<c:url value='/desinscription'/>"
                          onsubmit="return confirm('Voulez-vous vraiment vous désinscrire ? Votre compte sera désactivé et vous ne pourrez plus vous connecter.');">
                        <h2>Me désinscrire</h2>
                        <p>Votre compte sera désactivé : vous ne pourrez plus vous connecter.
                            Vos commentaires resteront affichés.</p>
                        <button type="submit" class="bouton bouton-danger">Me désinscrire</button>
                    </form>
                </c:if>
            </section>
        </main>
    </body>
</html>